let selectedType = "";

const cards = document.querySelectorAll(".pet-card");

cards.forEach(card => {

    card.addEventListener("click", () => {

        cards.forEach(c => c.classList.remove("selected"));

        card.classList.add("selected");

        selectedType = card.dataset.type;
    });
});

document.getElementById("adoptionForm")
    .addEventListener("submit", async (e) => {

        e.preventDefault();

        const name = document.getElementById("petName").value.trim();

        if (!selectedType || !name) {
            alert("Please select and name your pet!");
            return;
        }

        try {

            await api("/api/pets/adopt", "POST", {
                name: name,
                type: selectedType
            });

            window.location.href = "dashboard.html";

        } catch (error) {
            alert(error.message);
        }
    });
