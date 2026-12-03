

const prompt = require("prompt-sync")();

let people = Number(prompt("Enter number of people: "));
let pizzaType = prompt("Enter pizza type: ").toLowerCase();

let slicesPerBox = 0;
let pricePerBox = 0;

switch (pizzaType) {
    case "sapa size":
        slicesPerBox = 4;
        pricePerBox = 2500;
        break;
    case "small money":
        slicesPerBox = 6;
        pricePerBox = 2900;
        break;
    case "big boys":
        slicesPerBox = 8;
        pricePerBox = 4000;
        break;
    case "odogwu":
        slicesPerBox = 12;
        pricePerBox = 5200;
        break;
    default:
        console.log("Invalid pizza type");
        process.exit();
}

let boxes = Math.ceil(people / slicesPerBox);
let totalSlices = boxes * slicesPerBox;
let leftover = totalSlices - people;
let totalPrice = boxes * pricePerBox;

console.log("Number of boxes:", boxes);
console.log("Leftover slices:", leftover);
console.log("Total price:", totalPrice);
