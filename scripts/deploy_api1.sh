
set -euo pipefail

DOMAIN_API="app.54-237-118-59.sslip.io"
EMAIL="alexandra.moreno-l@mail.escuelaing.edu.co"

echo "[1/8] Update & install Java, Maven, Nginx, Git"
dnf -y update
dnf -y install java-17-amazon-corretto maven nginx git

echo "[2/8] Install certbot (Nginx)"
if ! dnf -y install python3-certbot-nginx; then
  dnf -y install snapd
  systemctl enable --now snapd.socket
  ln -sf /var/lib/snapd/snap /snap
  snap install core && snap refresh core
  snap install --classic certbot
  ln -sf /snap/bin/certbot /usr/bin/certbot
fi

echo "[3/8] Base nginx conf (HTTP -> HTTPS redirect + ACME)"
cat >/etc/nginx/conf.d/api.conf <<EOF
server {
  listen 80;
  server_name ${DOMAIN_API};
  location /.well-known/acme-challenge/ { root /usr/share/nginx/html; }
  location / { return 301 https://\$host\$request_uri; }
}
EOF

nginx -t && systemctl enable --now nginx

echo "[4/8] Obtain TLS cert and auto-configure 443 server"
certbot --nginx -d "$DOMAIN_API" -m "$EMAIL" --agree-tos -n

echo "[5/8] Add reverse proxy to Spring (edit server 443)"
conf="/etc/nginx/conf.d/api.conf"


if ! grep -q "proxy_pass http://127.0.0.1:8080" "$conf"; then
  awk '
    /listen 443/ { in443=1 }
    in443 && /location \// && /{/? { print; print "    proxy_pass http://127.0.0.1:8080;"; print "    proxy_set_header Host $host;"; print "    proxy_set_header X-Real-IP $remote_addr;"; print "    proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;"; print "    proxy_set_header X-Forwarded-Proto $scheme;"; next }
    { print }
  ' "$conf" > "${conf}.tmp" && mv "${conf}.tmp" "$conf"
fi

nginx -t && systemctl reload nginx

echo "[6/8] Build Spring app"
mkdir -p /opt/secure-api
cp -r api/* /opt/secure-api/
cd /opt/secure-api
mvn -q -DskipTests package

echo "[7/8] Create systemd service"
cat >/etc/systemd/system/secure-api.service <<'SERVICE'
[Unit]
Description=Secure API (Spring Boot)
After=network.target

[Service]
User=ec2-user
WorkingDirectory=/opt/secure-api
ExecStart=/usr/bin/java -jar /opt/secure-api/target/secure-api-0.0.1.jar
SuccessExitStatus=143
Restart=always
RestartSec=10

[Install]
WantedBy=multi-user.target
SERVICE

systemctl daemon-reload
systemctl enable --now secure-api

echo "[8/8] Smoke tests"
sleep 5
curl -fsS https://${DOMAIN_API}/api/health && echo " -> health OK" || (journalctl -u secure-api --no-pager -n 50; exit 1)

echo "DONE. Test: https://${DOMAIN_API}/api/health"
