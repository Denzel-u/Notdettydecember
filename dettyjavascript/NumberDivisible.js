let sum = 0;

for (let counter = 1; counter <= 100; counter++) {
    if (counter % 5 === 0) {
        sum = sum + counter;
    }
}

console.log("Sum =", sum);
