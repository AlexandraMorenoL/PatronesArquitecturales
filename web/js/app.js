// Cliente asíncrono: hace fetch por HTTPS a la API
const form = document.getElementById('loginForm');
const out  = document.getElementById('out');
const btn  = document.getElementById('check');

function print(obj) {
  out.textContent = typeof obj === 'string' ? obj : JSON.stringify(obj, null, 2);
}

btn.addEventListener('click', async () => {
  try {
    const r = await fetch('https://api.YOUR_DOMAIN/api/health');
    const data = await r.json();
    print(data);
  } catch (err) {
    print('Error: ' + err.message);
  }
});

form.addEventListener('submit', async (e) => {
  e.preventDefault();
  const u = document.getElementById('username').value;
  const p = document.getElementById('password').value;

  const auth = 'Basic ' + btoa(`${u}:${p}`);

  try {
    const r = await fetch('https://api.YOUR_DOMAIN/api/me', {
      method: 'GET',
      headers: { 'Authorization': auth }
    });
    if (!r.ok) throw new Error(`HTTP ${r.status}`);
    const data = await r.json();
    print(data);
  } catch (err) {
    print('Error: ' + err.message);
  }
});
