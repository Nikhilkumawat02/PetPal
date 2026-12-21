let pet = null;
let busy = false;

async function loadPet() {

    try {

        await api("/api/auth/me");

        const pets = await api("/api/pets/my");

        if (pets.length === 0) {
            window.location.href = "adoption.html";
            return;
        }

        pet = pets[0];

        updateDashboard();

    } catch (error) {

        alert(error.message);
        window.location.href = "login.html";
    }
}

function updateDashboard() {

    document.getElementById("petIcon").textContent =
        pet.icon + (pet.accessory || "");

    document.getElementById("petName").textContent = pet.name;

    document.getElementById("coins").textContent = pet.coins;

    document.getElementById("level").textContent = pet.level;

    ["hunger", "happiness", "energy", "health", "xp"]
        .forEach(stat => {

            const element = document.getElementById(stat);

            if (element) {
                element.style.width = pet[stat] + "%";

                if (element.tagName === "PROGRESS") {
                    element.value = pet[stat];
                }
            }
        });

    let status = "Happy 😊";

    if (pet.health < 30) status = "Sick 🤒";
    else if (pet.hunger >= 75) status = "Hungry 🍖";
    else if (pet.energy < 20) status = "Sleepy 😴";
    else if (pet.happiness < 40) status = "Sad 😢";

    document.getElementById("petStatus").textContent = status;
}

function showMessage(message) {
    showToast(message);

    const element = document.getElementById("message");

    if (element) {
        element.textContent = message;
    }

    const icon = document.getElementById("petIcon");

    icon.classList.remove("active");
    void icon.offsetWidth;
    icon.classList.add("active");
}

async function performAction(action, message) {

    if (!pet || busy) return;

    busy = true;

    try {

        pet = await api(
            `/api/pets/${pet.id}/${action}`,
            "POST"
        );

        updateDashboard();

        showMessage(message);

    } catch (error) {

        showMessage(error.message);

    } finally {

        busy = false;
    }
}

function feedPet() {
    performAction("feed", "Yummy! 🍖");
}

function playPet() {
    performAction("play", "That was fun! 🎾");
}

function sleepPet() {
    performAction("sleep", "Good night! 😴");
}

function cleanPet() {
    performAction("clean", "Feeling fresh! 🛁");
}

loadPet();

setInterval(async () => {

    if (!pet || busy) return;

    busy = true;

    try {
        pet = await api(`/api/pets/${pet.id}`);
        updateDashboard();
    } catch (error) {
        console.error(error.message);
    } finally {
        busy = false;
    }

}, 30000);
