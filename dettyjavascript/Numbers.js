const prompt = require("prompt-sync")();

let secretNumber = 25;

let guess = 0;

while (guess !== secretNumber) {

    guess = Number(prompt("Guess the secret number: "));

    if (guess > secretNumber) {
        console.log("Too high! Try again.");
    }

    else if (guess < secretNumber) {
        console.log("Too low! Try again.");
    }

    else {
        console.log("Congratulations! You guessed correctly.");
    }
}
