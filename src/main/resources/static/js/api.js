async function api(url, method = "GET", data = null) {

    const options = {
        method,
        credentials: "same-origin",
        headers: {
            "Content-Type": "application/json",
            "X-PetPal-Request": "PetPal"
        }
    };

    if (data !== null) {
        options.body = JSON.stringify(data);
    }

    const response = await fetch(url, options);
    const result = await response.json().catch(() => ({}));

    if (!response.ok) {
        throw new Error(
            result.message || result.detail ||
            `Request failed (${response.status})`
        );
    }

    return result;
}
