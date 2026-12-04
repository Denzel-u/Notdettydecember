let numbers = [10, 20, 30, 40, 50];

let value = 30;
let index = -1;

for (let counter = 0; counter < numbers.length; counter++) {
    if (numbers[counter] === value) {
        index = counter;
        break;
    }
}

console.log("Index =", index);
