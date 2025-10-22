document.addEventListener('DOMContentLoaded', () => {
    const loginModal = document.getElementById('loginModal');

    window.openLogin = function() {
        loginModal.classList.add('show');
    }

    window.closeLoginModal = function() {
        loginModal.classList.remove('show');
        setTimeout(() => { loginModal.style.display = 'none'; }, 300);
        loginModal.style.display = 'block';
    }

    // Закрытие модального окна при клике вне него
    window.onclick = function(event) {
        if (event.target === loginModal) closeLoginModal();
    }
});