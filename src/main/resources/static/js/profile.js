function openTab(evt, tabId) {
    document.querySelectorAll('.tab-content').forEach(c => c.classList.remove('active'));
    document.getElementById(tabId).classList.add('active');

    document.querySelectorAll('.tab').forEach(t => t.classList.remove('active'));
    evt.target.classList.add('active');
}

function enableEdit() {
    document.querySelectorAll('#profileForm input').forEach(i => {
        i.disabled = false;
    });
    document.querySelector('.save-btn').disabled = false;
}