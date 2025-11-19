import http from "k6/http";
import { sleep, check } from "k6";

export let options = {
    vus: 20,                     // nombre d’utilisateurs simultanés
    duration: "20s",            // durée totale du test
    thresholds: {
        http_req_duration: ["p(95)<1500"], // 95% des requêtes < 1.5 sec
        http_req_failed: ["rate<0.01"],    // < 1% d’erreurs
    },
};

export default function () {
    const url = "http://localhost:8080/api/v1/deals/import";
    const payload = JSON.stringify({
        dealId: "PERF-" + Math.random(),
        fromCurrency: "USD",
        toCurrency: "EUR",
        amount: 100
    });

    const params = {
        headers: { "Content-Type": "application/json" },
    };

    const res = http.post(url, payload, params);

    check(res, {
        "Status is 200": (r) => r.status === 200,
        "Response time acceptable": (r) => r.timings.duration < 1500
    });

    sleep(0.3);
}
