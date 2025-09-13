const registerForm = document.getElementById('registerForm');
const successDiv = document.querySelector('.success-message');
const errorDiv = document.querySelector('.error-message');

registerForm.addEventListener('submit', async (e) => {
    e.preventDefault();

    // Input değerlerini al
    const fullName = document.getElementById('fullName').value.trim();
    const email = document.getElementById('email').value.trim();
    const password = document.getElementById('password').value.trim();

    // Mesajları temizle
    successDiv.innerHTML = '';
    errorDiv.innerHTML = '';

    try {
        const response = await fetch('/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ fullName, email, password })
        });

        const data = await response.json();

        if (response.ok) {
            // Başarılı kayıt
            successDiv.innerHTML = `<p>Kayıt başarılı! Doğrulama kodu: ${data.verificationCode}</p>`;
            // Opsiyonel: 2-3 saniye sonra login sayfasına yönlendirme
            setTimeout(() => {
                window.location.href = '/verify';
            }, 2000);
        } else {
            // API’den gelen hata mesajı
            errorDiv.innerHTML = `<p>${data.message || 'Kayıt sırasında bir hata oluştu!'}</p>`;
        }

    } catch (err) {
        console.error('Register Error:', err);
        errorDiv.innerHTML = `<p>Sunucu ile bağlantı kurulamadı!</p>`;
    }
});
