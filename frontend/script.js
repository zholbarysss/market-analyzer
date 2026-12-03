let prices = [];
let dates = [];
let priceChart;
let benchmarkChart;

const $ = id => document.getElementById(id);

Chart.defaults.color = "#94a3b8";

async function api(url) {
    const response = await fetch(url);
    if (!response.ok) {
        throw new Error(await response.text());
    }
    return response.json();
}

async function action(fn) {
    try {
        $("status").textContent = "";
        await fn();
    } catch (error) {
        $("status").textContent = error.message;
    }
}

async function loadData() {
    await action(async () => {
        const data = await api("/api/data?symbol=" + $("symbol").value);
        prices = data.prices;
        dates = data.dates;

        for (const id of ["start", "end", "updateDate"]) {
            $(id).min = dates[0];
            $(id).max = dates[dates.length - 1];
        }

        $("start").value = dates[0];
        $("end").value = dates[dates.length - 1];
        $("updateDate").value = dates[dates.length - 1];
        $("records").textContent = prices.length + " trading days";

        await analyze();
    });
}

function drawPrices(l, r) {
    if (priceChart) priceChart.destroy();

    priceChart = new Chart($("priceChart"), {
        type: "line",
        data: {
            labels: dates.slice(l, r + 1),
            datasets: [{
                label: $("symbol").value + " Adjusted Close (USD)",
                data: prices.slice(l, r + 1),
                borderColor: "#38bdf8",
                backgroundColor: "#38bdf822",
                fill: true,
                pointRadius: 0,
                borderWidth: 2
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            animation: false
        }
    });
}

async function analyze() {
    await action(async () => {
        const l = dates.findIndex(d => d >= $("start").value);
        let r = dates.length - 1;

        while (r >= 0 && dates[r] > $("end").value) r--;

        if (l < 0 || r < l) {
            throw new Error("Select a valid date range");
        }

        const result = await api(`/api/analyze?l=${l}&r=${r}`);

        for (const key of ["min", "max", "average", "sum", "profit"]) {
            $(key).textContent = "$" + result[key].toFixed(2);
        }

        drawPrices(l, r);
    });
}

async function updatePrice() {
    await action(async () => {
        const i = dates.indexOf($("updateDate").value);
        const value = Number($("newPrice").value);

        if (i < 0 || !Number.isFinite(value) || value <= 0) {
            throw new Error("Select a trading day and a positive price");
        }

        const data = await api(`/api/update?i=${i}&value=${value}`);
        prices = data.prices;

        await analyze();
    });
}

async function resetPrices() {
    await action(async () => {
        const data = await api("/api/reset");
        prices = data.prices;
        await analyze();
    });
}

async function benchmark() {
    await action(async () => {
        const times = await api("/api/benchmark");

        if (benchmarkChart) benchmarkChart.destroy();

        benchmarkChart = new Chart($("benchmarkChart"), {
            type: "bar",
            data: {
                labels: [
                    "Brute Force",
                    "Prefix Sum",
                    "Fenwick Tree",
                    "Segment Tree"
                ],
                datasets: [{
                    label: "Execution Time (ms)",
                    data: times,
                    backgroundColor: [
                        "#ef4444",
                        "#22c55e",
                        "#38bdf8",
                        "#a78bfa"
                    ]
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                scales: {
                    y: { beginAtZero: true }
                }
            }
        });
    });
}

$("symbol").addEventListener("change", loadData);
loadData();