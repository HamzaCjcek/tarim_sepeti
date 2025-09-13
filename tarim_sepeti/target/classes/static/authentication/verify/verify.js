// Basit doğrulama JS
const form = document.querySelector('form');
const codeInput = document.getElementById('code');
const codeError = document.getElementById('codeError');

form.addEventListener('submit', (e) => {
    if (!codeInput.value.trim()) {
        e.preventDefault();
        codeError.textContent = 'Doğrulama kodu zorunludur';
        codeInput.focus();
    } else {
        codeError.textContent = '';
    }
});