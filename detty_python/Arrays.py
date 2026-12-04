numbers = [10, 20, 30, 40, 50]

value = 90
index = -1

for counter in range(len(numbers)):
    if numbers[counter] == value:
        index = counter
        break

print("Index =", index)
