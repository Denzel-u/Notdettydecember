balance = 1000

choice = 0

while choice != 4:

    print("\n===== ATM MENU =====")
    print("1. Deposit")
    print("2. Withdraw")
    print("3. Check Balance")
    print("4. Exit")

    choice = int(input("Enter your choice: "))

    if choice == 1:

        deposit = int(input("Enter deposit amount: "))

        if deposit > 0:
            balance = balance + deposit
            print("Deposit successful!")

        else:
            print("Invalid deposit amount.")

    elif choice == 2:

        withdrawal = int(input("Enter withdrawal amount: "))

        if withdrawal <= 0:
            print("Invalid withdrawal amount.")

        elif withdrawal > balance:
            print("Insufficient balance.")

        else:
            balance = balance - withdrawal
            print("Withdrawal successful!")

    elif choice == 3:

        print("Your balance is:", balance)

    elif choice == 4:

        print("Thank you for using our ATM.")

    else:
        print("Invalid choice.")
