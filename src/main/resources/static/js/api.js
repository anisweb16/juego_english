const API_BASE = "http://localhost:8080/api/quiz";

async function startGame() {
    const res = await fetch(`${API_BASE}/start`);
    return res.text();
}

async function getQuestion(gameId) {
    const res = await fetch(`${API_BASE}/question/${gameId}`);
    return res.json();
}

async function sendAnswer(gameId, index) {
    const res = await fetch(`${API_BASE}/answer/${gameId}/${index}`);
    return res.json();
}

async function getStatus(gameId) {
    const res = await fetch(`${API_BASE}/status/${gameId}`);
    return res.json();
}
