number = int(input("Enter a number: "))

is_prime = True

if number <= 1:
    is_prime = False

else:
    for counter in range(2, number // 2 + 1):

        if number % counter == 0:
            is_prime = False
            break

if is_prime:
    print(number, "is a prime number")
else:
    print(number, "is not a prime number")

print("Prime numbers between 1 and", number, ":")

for current_number in range(2, number + 1):

    prime = True

    for counter in range(2, current_number // 2 + 1):

        if current_number % counter == 0:
            prime = False
            break

    if prime:
        print(current_number, end=" ")
