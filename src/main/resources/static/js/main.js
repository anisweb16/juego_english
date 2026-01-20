document.getElementById("startBtn").onclick = async () => {
    gameId = await startGame();
    document.getElementById("startBtn").style.display = "none";
    document.getElementById("quiz").classList.remove("hidden");
    document.getElementById("score").innerText = "Score: 0";
    document.getElementById("progress").innerText = "Question 1 / 10";
    loadQuestion();
};
