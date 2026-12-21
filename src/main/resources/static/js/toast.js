function showToast(message, type = "success") {

    const toast = document.createElement("div");

    toast.className = "petpal-toast " + type;
    toast.setAttribute("role", "status");

    toast.textContent =
        (type === "error" ? "⚠️ " : "💜 ") + message;

    document.body.appendChild(toast);

    setTimeout(() => toast.remove(), 3000);
}
