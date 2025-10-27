document.addEventListener('DOMContentLoaded', () => {
    const themeToggleButton = document.getElementById('theme-toggle-button');
    const themeIcon = document.getElementById('theme-icon');

    // Função única para aplicar o tema.
    // Ela lê o localStorage e aplica a classe no <html> e o ícone correto.
    function applyTheme(theme) {
        if (theme === 'dark') {
            document.documentElement.classList.add('dark-theme');
            if (themeIcon) {
                themeIcon.classList.remove('fa-sun');
                themeIcon.classList.add('fa-moon');
            }
        } else {
            document.documentElement.classList.remove('dark-theme');
            if (themeIcon) {
                themeIcon.classList.remove('fa-moon');
                themeIcon.classList.add('fa-sun');
            }
        }
    }

    // Adiciona a função de clique ao botão, se ele existir.
    if (themeToggleButton) {
        themeToggleButton.addEventListener('click', () => {
            // Verifica qual será o novo tema.
            const newTheme = document.documentElement.classList.contains('dark-theme') ? 'light' : 'dark';
            // Salva a preferência.
            localStorage.setItem('theme', newTheme);
            // Aplica o novo tema.
            applyTheme(newTheme);
        });
    }

    // O script "anti-piscada" no <head> já definiu o tema na tag <html>.
    // Esta chamada, que roda depois, apenas garante que o ÍCONE (sol/lua)
    // esteja correto no carregamento da página.
    const currentTheme = localStorage.getItem('theme') || 'light';
    applyTheme(currentTheme);
});