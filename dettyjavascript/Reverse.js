let numbers = [10, 20, 30, 40, 50];

let start = 0;
let end = numbers.length - 1;

while (start < end) {
    let temp = numbers[start];

    numbers[start] = numbers[end];
    numbers[end] = temp;

    start++;
    end--;
}

console.log(numbers);
