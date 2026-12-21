const loginForm = document.getElementById("loginForm");
const registerForm = document.getElementById("registerForm");

if (registerForm) {
    registerForm.addEventListener("submit", async (e) => {
        e.preventDefault();

        const name = registerForm.querySelector('input[type="text"]').value;
        const email = registerForm.querySelector('input[type="email"]').value;
        const password = registerForm.querySelector('input[type="password"]').value;

        try {
            await api("/api/auth/register", "POST", {
                name, email, password
            });

            alert("Registration successful!");
            location.href = "login.html";

        } catch (error) {
            alert(error.message);
        }
    });
}

if (loginForm) {
    loginForm.addEventListener("submit", async (e) => {
        e.preventDefault();

        const email = loginForm.querySelector('input[type="email"]').value;
        const password = loginForm.querySelector('input[type="password"]').value;

        try {
            await api("/api/auth/login", "POST", {
                email, password
            });

            const pets = await api("/api/pets/my");

            location.href = pets.length
                ? "dashboard.html"
                : "adoption.html";

        } catch (error) {
            alert(error.message);
        }
    });
}
