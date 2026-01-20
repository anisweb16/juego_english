let gameId = null;
const TOTAL_QUESTIONS = 10;

async function updateProgress() {
    const status = await getStatus(gameId);

    document.getElementById("progress").innerText =
        `Question ${status.currentQuestionIndex + 1} / ${TOTAL_QUESTIONS}`;

    const percent = ((status.currentQuestionIndex) / TOTAL_QUESTIONS) * 100;
    document.getElementById("progressFill").style.width = percent + "%";

    if (status.finished) {
        document.getElementById("quiz").classList.add("hidden");
        document.getElementById("finalScreen").classList.remove("hidden");
        document.getElementById("finalScore").innerText =
            `Final Score: ${status.score} / ${TOTAL_QUESTIONS}`;
    }
}

async function loadQuestion() {
    const data = await getQuestion(gameId);
    if (!data) return;

    await updateProgress();

    document.getElementById("question").innerText = data.text;
    const optionsDiv = document.getElementById("options");
    optionsDiv.innerHTML = "";

    data.options.forEach((opt, index) => {
        const btn = document.createElement("button");
        btn.innerText = opt;
        btn.onclick = () => answer(index);
        optionsDiv.appendChild(btn);
    });
}

async function answer(index) {
    const result = await sendAnswer(gameId, index);
    const statusText = document.getElementById("status");

    if (result.correct) {
        statusText.innerText = "Correct!";
        statusText.className = "correct";
        document.getElementById("score").innerText =
            "Score: " + result.score;

        setTimeout(loadQuestion, 700);
    } else {
        statusText.innerText = "Wrong! Game Restarted";
        statusText.className = "wrong";

        setTimeout(async () => {
            gameId = await startGame();
            document.getElementById("score").innerText = "Score: 0";
            document.getElementById("status").innerText = "";
            loadQuestion();
        }, 1500);
    }
}
