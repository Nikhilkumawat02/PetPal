
if ("serviceWorker" in navigator) {

    window.addEventListener("load", () => {

        navigator.serviceWorker
            .register("./service-worker.js")
            .then(() => {
                console.log("PetPal PWA Ready");
            })
            .catch(error => {
                console.error("PWA Error:", error);
            });

    });
}
