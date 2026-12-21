let pet = null;
let products = [];
let inventory = [];
let busy = false;

const page = document.body.dataset.page;

async function loadStore() {
    try {
        await api("/api/auth/me");

        const pets = await api("/api/pets/my");

        if (!pets.length) {
            location.href = "adoption.html";
            return;
        }

        pet = pets[0];

        products = await api("/api/shop/items");

        inventory = await api(
            `/api/shop/inventory/${pet.id}`
        );

        render();

    } catch (error) {
        notify(error.message);
    }
}

function notify(message) {
    const notice = document.getElementById("notice");

    if (notice) notice.textContent = message;
    else alert(message);
}

function setText(id, value) {
    const element = document.getElementById(id);
    if (element) element.textContent = value;
}

function render() {

    setText("balance", pet.coins);
    setText("preview", pet.icon + (pet.accessory || ""));
    setText("name", pet.name);
    setText("type", pet.type);
    setText("level", pet.level);

    const container = document.getElementById("items");

    if (!container) return;

    let items = [];

    if (page === "shop") {
        items = products.map(item => ({
            ...item,
            quantity: 0
        }));
    }

    if (page === "inventory") {
        items = inventory
            .filter(i => i.quantity > 0)
            .map(i => ({
                ...i.item,
                quantity: i.quantity
            }));
    }

    if (page === "customize") {
        items = inventory
            .filter(i => i.quantity > 0 &&
                i.item.type === "accessory")
            .map(i => ({
                ...i.item,
                quantity: i.quantity
            }));
    }

    container.innerHTML = "";

    if (!items.length) {
        container.textContent = "No items available.";
        return;
    }

    items.forEach(item => {

        const card = document.createElement("div");
        card.className = "item-card";

        const icon = document.createElement("h1");
        icon.textContent = item.icon;

        const name = document.createElement("h3");
        name.textContent = item.name;

        const details = document.createElement("p");
        details.textContent = page === "shop"
            ? `🪙 ${item.price}`
            : `Quantity: ${item.quantity}`;

        const button = document.createElement("button");
        button.className = "btn";

        button.textContent = page === "shop"
            ? "Buy"
            : page === "customize" ? "Equip" : "Use";

        button.onclick = () => page === "shop"
            ? buyItem(item.id)
            : useItem(item.id);

        card.append(icon, name, details, button);
        container.appendChild(card);
    });
}

async function itemAction(action, itemId) {

    if (busy || !pet) return;

    busy = true;

    try {

        pet = await api(
            `/api/shop/${action}/${pet.id}/${itemId}`,
            "POST"
        );

        inventory = await api(
            `/api/shop/inventory/${pet.id}`
        );

        render();

        notify(action === "buy"
            ? "Purchase successful! 🎉"
            : "Item used successfully! 💜");

    } catch (error) {
        notify(error.message);
    } finally {
        busy = false;
    }
}

function buyItem(id) {
    itemAction("buy", id);
}

function useItem(id) {
    itemAction("use", id);
}

async function renamePet() {

    const name = document.getElementById("newName").value.trim();

    if (!name || name.length > 25) {
        notify("Enter a valid pet name.");
        return;
    }

    try {
        pet = await api(
            `/api/pets/${pet.id}/rename`,
            "POST",
            { name }
        );

        render();
        notify("Pet renamed successfully!");

    } catch (error) {
        notify(error.message);
    }
}

async function removeAccessory() {

    try {
        pet = await api(
            `/api/pets/${pet.id}/remove-accessory`,
            "POST"
        );

        render();
        notify("Accessory removed!");

    } catch (error) {
        notify(error.message);
    }
}

async function logout() {
    try {
        await api("/api/auth/logout", "POST");
        location.href = "login.html";
    } catch (error) {
        notify(error.message);
    }
}

loadStore();
