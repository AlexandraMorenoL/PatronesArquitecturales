
set -euo pipefail

DOMAIN_APP="app.3-215-246-100.sslip.io"
EMAIL="alexandra.moreno-l@mail.escuelaing.edu.co"


echo "[1/6] Update & install Apache"
dnf -y update
dnf -y install httpd git

systemctl enable --now httpd

echo "[2/6] Install certbot (Apache)"
if ! dnf -y install python3-certbot-apache; then
  dnf -y install snapd
  systemctl enable --now snapd.socket
  ln -sf /var/lib/snapd/snap /snap
  snap install core && snap refresh core
  snap install --classic certbot
  ln -sf /snap/bin/certbot /usr/bin/certbot
fi

echo "[3/6] Place static files"
mkdir -p /var/www/html/js


cp -r web/* /var/www/html/

echo "[4/6] Obtain TLS cert for ${DOMAIN_APP}"
certbot --apache -d "$DOMAIN_APP" -m "$EMAIL" --agree-tos -n --redirect

echo "[5/6] SELinux/Permissions tweaks (if needed)"
chown -R apache:apache /var/www/html || true

echo "[6/6] Reload Apache"
systemctl reload httpd

echo "DONE. Test: https://${DOMAIN_APP}"
