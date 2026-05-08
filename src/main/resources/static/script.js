const API_URL = "/api/properties";

const state = {
    page: 0,
    size: 6,
    totalPages: 0
};

const filterForm = document.getElementById("filterForm");
const propertyGrid = document.getElementById("propertyGrid");
const resultSummary = document.getElementById("resultSummary");
const message = document.getElementById("message");
const pageInfo = document.getElementById("pageInfo");
const previousPage = document.getElementById("previousPage");
const nextPage = document.getElementById("nextPage");

document.addEventListener("DOMContentLoaded", () => {
    loadProperties();
});

filterForm.addEventListener("submit", (event) => {
    event.preventDefault();
    state.page = 0;
    loadProperties();
});

document.getElementById("resetButton").addEventListener("click", () => {
    filterForm.reset();
    state.page = 0;
    loadProperties();
});

document.getElementById("refreshButton").addEventListener("click", () => {
    loadProperties();
});

previousPage.addEventListener("click", () => {
    if (state.page > 0) {
        state.page -= 1;
        loadProperties();
    }
});

nextPage.addEventListener("click", () => {
    if (state.page + 1 < state.totalPages) {
        state.page += 1;
        loadProperties();
    }
});

document.getElementById("addSampleButton").addEventListener("click", async () => {
    const demoProperty = {
        title: "New Metro Heights",
        bhk: "2 BHK",
        location: "Delhi",
        price: 8600000,
        areaSqFt: 1320,
        description: "Newly added demo listing with lift, security, and easy metro connectivity.",
        imageUrl: "https://images.unsplash.com/photo-1600047509807-ba8f99d2cdde?auto=format&fit=crop&w=900&q=80"
    };

    try {
        await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(demoProperty)
        }).then(handleResponse);
        state.page = 0;
        await loadProperties();
    } catch (error) {
        showMessage(error.message);
    }
});

async function loadProperties() {
    hideMessage();
    propertyGrid.innerHTML = "<div class=\"loading\">Loading properties...</div>";

    const params = new URLSearchParams();
    appendIfPresent(params, "bhk", document.getElementById("bhk").value);
    appendIfPresent(params, "location", document.getElementById("location").value);
    appendIfPresent(params, "minPrice", document.getElementById("minPrice").value);
    appendIfPresent(params, "maxPrice", document.getElementById("maxPrice").value);
    params.append("page", state.page);
    params.append("size", state.size);
    params.append("sortBy", document.getElementById("sortBy").value);
    params.append("direction", document.getElementById("direction").value);

    try {
        const data = await fetch(`${API_URL}?${params.toString()}`).then(handleResponse);
        state.totalPages = data.totalPages;
        renderProperties(data.content);
        updateSummary(data);
        updatePagination();
    } catch (error) {
        propertyGrid.innerHTML = "";
        resultSummary.textContent = "Unable to load listings.";
        showMessage(error.message);
    }
}

function renderProperties(properties) {
    if (!properties.length) {
        propertyGrid.innerHTML = "<div class=\"loading\">No properties matched your filters.</div>";
        return;
    }

    propertyGrid.innerHTML = properties.map((property) => `
        <article class="property-card">
            <img src="${escapeHtml(property.imageUrl || "")}" alt="${escapeHtml(property.title)}">
            <div class="property-body">
                <div class="property-title-row">
                    <h3>${escapeHtml(property.title)}</h3>
                    <span class="badge">${escapeHtml(property.bhk)}</span>
                </div>
                <div class="price">${formatPrice(property.price)}</div>
                <div class="property-meta">
                    <span>${escapeHtml(property.location)}</span>
                    <span>${property.areaSqFt} sq.ft</span>
                </div>
                <p class="description">${escapeHtml(property.description || "No description available.")}</p>
            </div>
        </article>
    `).join("");
}

function updateSummary(data) {
    const start = data.totalElements === 0 ? 0 : data.number * data.size + 1;
    const end = Math.min((data.number + 1) * data.size, data.totalElements);
    resultSummary.textContent = `Showing ${start}-${end} of ${data.totalElements} properties`;
}

function updatePagination() {
    pageInfo.textContent = state.totalPages === 0 ? "Page 0 of 0" : `Page ${state.page + 1} of ${state.totalPages}`;
    previousPage.disabled = state.page === 0;
    nextPage.disabled = state.page + 1 >= state.totalPages;
}

async function handleResponse(response) {
    const data = await response.json();
    if (!response.ok) {
        throw new Error(data.message || "Request failed.");
    }
    return data;
}

function appendIfPresent(params, key, value) {
    if (value && value.trim() !== "") {
        params.append(key, value.trim());
    }
}

function formatPrice(price) {
    return new Intl.NumberFormat("en-IN", {
        style: "currency",
        currency: "INR",
        maximumFractionDigits: 0
    }).format(price);
}

function escapeHtml(value) {
    return String(value)
        .replaceAll("&", "&amp;")
        .replaceAll("<", "&lt;")
        .replaceAll(">", "&gt;")
        .replaceAll("\"", "&quot;")
        .replaceAll("'", "&#039;");
}

function showMessage(text) {
    message.textContent = text;
    message.hidden = false;
}

function hideMessage() {
    message.hidden = true;
    message.textContent = "";
}
