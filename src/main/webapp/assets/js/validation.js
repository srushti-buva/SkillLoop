// Bootstrap validation, password match and confirm before delete.
document.querySelectorAll('.needs-validation').forEach(form => {
  form.addEventListener('submit', event => {
    const pass = form.querySelector('[name=password]');
    const again = form.querySelector('[name=confirmPassword]');
    if (pass && again) again.setCustomValidity(pass.value === again.value ? '' : 'Passwords do not match');
    if (!form.checkValidity()) {
      event.preventDefault();
      form.reportValidity();
    }
    form.classList.add('was-validated');
  });
});
document.querySelectorAll('[data-confirm]').forEach(button => {
  button.addEventListener('click', event => {
    if (!confirm(button.dataset.confirm)) event.preventDefault();
  });
});
