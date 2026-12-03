const prompt = require("prompt-sync")();

let number = Number(prompt("Enter a number: "));

let isPrime = true;

if (number <= 1) {
    isPrime = false;
} else {
    for (let counter = 2; counter <= number / 2; counter++) {

        if (number % counter === 0) {
            isPrime = false;
            break;
        }
    }
}

if (isPrime) {
    console.log(number + " is a prime number");
} else {
    console.log(number + " is not a prime number");
}

console.log("Prime numbers between 1 and " + number + ":");

for (let currentNumber = 2; currentNumber <= number; currentNumber++) {

    let prime = true;

    for (let counter = 2; counter <= currentNumber / 2; counter++) {

        if (currentNumber % counter === 0) {
            prime = false;
            break;
        }
    }

    if (prime) {
        console.log(currentNumber + " ");
    }
}
