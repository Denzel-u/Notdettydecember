const prompt = require("prompt-sync")();

let balance = 1000;

let choice = 0;

while (choice !== 4) {

    console.log("\n===== ATM MENU =====");
    console.log("1. Deposit");
    console.log("2. Withdraw");
    console.log("3. Check Balance");
    console.log("4. Exit");

    choice = Number(prompt("Enter your choice: "));

    switch (choice) {

        case 1:

            let deposit = Number(prompt("Enter deposit amount: "));

            if (deposit > 0) {
                balance = balance + deposit;
                console.log("Deposit successful!");
            } else {
                console.log("Invalid deposit amount.");
            }

            break;

        case 2:

            let withdrawal = Number(prompt("Enter withdrawal amount: "));

            if (withdrawal <= 0) {
                console.log("Invalid withdrawal amount.");
            }

            else if (withdrawal > balance) {
                console.log("Insufficient balance.");
            }

            else {
                balance = balance - withdrawal;
                console.log("Withdrawal successful!");
            }

            break;

        case 3:

            console.log("Your balance is:", balance);

            break;

        case 4:

            console.log("Thank you for using our ATM.");

            break;

        default:

            console.log("Invalid choice.");
    }
}
