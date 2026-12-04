first = 0
second = 1

while first <= 100:
    print(first, end=" ")

    next_number = first + second
    first = second
    second = next_number
