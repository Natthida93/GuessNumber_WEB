let systemNo = Math.floor(Math.random() * 100) + 1;
let limit_Attempt = 7;
let won = false;

const guessField = document.getElementById('guessField');
const guessButton = document.getElementById('guessButton');
const outputArea = document.getElementById('outputArea');
const attemptsDisplay = document.getElementById('attempts');

attemptsDisplay.textContent = `Attempts left: ${limit_Attempt}`;

guessButton.addEventListener('click', processGuess);
guessField.addEventListener('keypress', function(e){
    if(e.key === 'Enter') processGuess();
});

function processGuess() {
    const input = guessField.value.trim();
    if(input === '') {
        alert('❌ Please enter a number.');
        return;
    }

    const guess = parseInt(input);
    if(isNaN(guess) || guess < 1 || guess > 100) {
        alert('❌ Enter a valid number between 1 and 100.');
        return;
    }

    limit_Attempt--;
    attemptsDisplay.textContent = `Attempts left: ${limit_Attempt}`;

    if(guess === systemNo) {
        won = true;
        outputArea.innerHTML += `✅ Correct! The number was ${systemNo}<br>`;
        endGame();
    } else if(guess < systemNo) {
        outputArea.innerHTML += `⬆️ Too low!<br>`;
    } else {
        outputArea.innerHTML += `⬇️ Too high!<br>`;
    }

    if(Math.abs(systemNo - guess) <= 5 && guess !== systemNo) {
        outputArea.innerHTML += `🔥 You're very close!<br>`;
    }

    if(limit_Attempt <= 0 && !won) {
        outputArea.innerHTML += `💀 Out of attempts! The number was ${systemNo}<br>`;
        endGame();
    }

    guessField.value = '';
    guessField.focus();
}

function endGame() {
    guessField.disabled = true;
    guessButton.disabled = true;
}
