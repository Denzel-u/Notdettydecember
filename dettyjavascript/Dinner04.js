function mergeArrays(array1, array2) {

    let result = [];

    let counter1 = 0;
    let counter2 = 0;

    while (counter1 < array1.length && counter2 < array2.length) {

        if (array1[counter1] < array2[counter2]) {
            result.push(array1[counter1]);
            counter1++;
        } else {
            result.push(array2[counter2]);
            counter2++;
        }
    }

    while (counter1 < array1.length) {
        result.push(array1[counter1]);
        counter1++;
    }

    while (counter2 < array2.length) {
        result.push(array2[counter2]);
        counter2++;
    }

    return result;
}


let array1 = [1, 3, 5, 7];
let array2 = [2, 4, 6, 8];

let merged = mergeArrays(array1, array2);

console.log(merged);
