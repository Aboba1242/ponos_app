function openTab(evt, tabId) {
    document.querySelectorAll(".tab-content").forEach(c => c.classList.remove("active"));
    document.querySelectorAll(".tab").forEach(b => b.classList.remove("active"));

    document.getElementById(tabId).classList.add("active");
    evt.currentTarget.classList.add("active");
}

function toggleEdit() {
    document.getElementById("editForm").style.display =
        document.getElementById("editForm").style.display === "none" ? "block" : "none";
    document.getElementById("tabProfile").style.display =
        document.getElementById("tabProfile").style.display === "none" ? "block" : "none";
}