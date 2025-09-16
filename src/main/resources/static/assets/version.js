document.addEventListener('DOMContentLoaded', () => {
  fetch('/public/api/version', { credentials: 'same-origin' })
  .then(r => r.json())
  .then(d => {
    const el = document.getElementById('version');
    if (!el) return;
    el.textContent = `Welcome, Legal-Referential! Build V${d.buildVersion}`;
  })
  .catch(() => {
    const el = document.getElementById('version');
    if (el) el.textContent = 'Version unavailable';
  });
});
