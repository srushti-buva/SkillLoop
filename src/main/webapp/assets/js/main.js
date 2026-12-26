// Show toasts and highlight the current menu link.
document.querySelectorAll('.toast').forEach(t => new bootstrap.Toast(t, { delay: 5000 }).show());
document.querySelectorAll('.sidebar .nav-link').forEach(a => {
  if (a.pathname === location.pathname) a.classList.add('active');
});
