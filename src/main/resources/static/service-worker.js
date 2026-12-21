
const CACHE = "petpal-v3";

const FILES = [
    "./index.html",
    "./login.html",
    "./register.html",
    "./adoption.html",
    "./dashboard.html",
    "./shop.html",
    "./inventory.html",
    "./customize.html",
    "./profile.html",
    "./css/style.css",
    "./css/auth.css",
    "./css/adoption.css",
    "./css/dashboard.css",
    "./css/pages.css",
    "./css/animations.css",
    "./js/app.js",
    "./js/auth.js",
    "./js/adoption.js",
    "./js/pet.js",
    "./js/store.js",
    "./manifest.json",
    "./assets/icons/icon.svg"
];

self.addEventListener("install", event => {
    event.waitUntil(
        caches.open(CACHE)
            .then(cache => cache.addAll(FILES))
            .then(() => self.skipWaiting())
    );
});

self.addEventListener("activate", event => {
    event.waitUntil(
        caches.keys().then(keys =>
            Promise.all(
                keys.filter(key =>
                    key.startsWith("petpal-") && key !== CACHE
                ).map(key => caches.delete(key))
            )
        ).then(() => self.clients.claim())
    );
});

self.addEventListener("fetch", event => {

    const url = new URL(event.request.url);

    if (event.request.method !== "GET" ||
        url.origin !== self.location.origin ||
        url.pathname.startsWith("/api/")) return;

    event.respondWith(
        fetch(event.request).catch(async () => {
            return await caches.match(event.request) ||
                (event.request.mode === "navigate"
                    ? await caches.match("./index.html")
                    : null) ||
                new Response("You are offline.", {
                    status: 503
                });
        })
    );
});
