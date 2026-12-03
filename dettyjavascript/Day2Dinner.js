function secondLargest(numbers) {

    let largest = numbers[0];
    let second = null;

    for (let counter = 0; counter < numbers.length; counter++) {

        if (numbers[counter] > largest) {
            second = largest;
            largest = numbers[counter];
        }

        else if (numbers[counter] < largest) {

            if (second === null || numbers[counter] > second) {
                second = numbers[counter];
            }
        }
    }

    if (second === null) {
        throw new Error("No second largest distinct number");
    }

    return second;
}


function countNegative(numbers) {

    let count = 0;

    for (let counter = 0; counter < numbers.length; counter++) {

        if (numbers[counter] < 0) {
            count++;
        }
    }

    return count;
}


let numbers = [10, 20, 30, 40, 50, -5, -10, -15];

console.log("Second largest:", secondLargest(numbers));

console.log("Negative numbers:", countNegative(numbers));
