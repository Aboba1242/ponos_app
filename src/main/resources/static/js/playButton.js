document.addEventListener('DOMContentLoaded', () => {
    const audio = document.getElementById('audio');
    const playBtn = document.getElementById('playPauseBtn');
    const progressBar = document.getElementById('progressBar');
    const currentTimeEl = document.getElementById('currentTime');
    const durationEl = document.getElementById('duration');

    if (!audio || !playBtn || !progressBar) return;

    // Форматируем секунды в MM:SS
    function formatTime(sec) {
        const minutes = Math.floor(sec / 60);
        const seconds = Math.floor(sec % 60);
        return minutes + ':' + (seconds < 10 ? '0' : '') + seconds;
    }

    // Кнопка Play/Pause
    playBtn.addEventListener('click', () => {
        if (audio.paused) {
            audio.play();
            playBtn.textContent = '❚❚'; // пауза
        } else {
            audio.pause();
            playBtn.textContent = '▶'; // воспроизвести
        }
    });

    // Устанавливаем длительность при загрузке метаданных
    audio.addEventListener('loadedmetadata', () => {
        durationEl.textContent = formatTime(audio.duration);
    });

    // Обновление полосы прогресса и текущего времени
    audio.addEventListener('timeupdate', () => {
        if(audio.duration) {
            const progress = (audio.currentTime / audio.duration) * 100;
            progressBar.value = progress;
            currentTimeEl.textContent = formatTime(audio.currentTime);
        }
    });

    // Перемотка по полоске
    progressBar.addEventListener('input', () => {
        if(audio.duration) {
            audio.currentTime = (progressBar.value / 100) * audio.duration;
        }
    });

    const volumeSlider = document.getElementById('volumeSlider');
    const volumeIcon = document.getElementById('volumeIcon');

    if (volumeSlider) {
        volumeSlider.addEventListener('input', () => {
            audio.volume = volumeSlider.value / 100;

            if (audio.volume === 0) volumeIcon.textContent = '🔈';
            else if (audio.volume < 0.5) volumeIcon.textContent = '🔉';
            else volumeIcon.textContent = '🔊';
        });
    }

});