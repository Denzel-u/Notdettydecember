function countNegative(numbers) {

    let count = 0;

    for (let counter = 0; counter < numbers.length; counter++) {

        if (numbers[counter] < 0) {
            count++;
        }
    }

    return count;
}

let numbers = [10, -5, 20, -3, -8, 7, 0];

console.log("Negative numbers:", countNegative(numbers));
