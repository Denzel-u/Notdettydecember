

word = "BREAKFAST"

for counter in range(len(word)):
    if counter % 2 == 0:
        print(word[counter])




sum = 0

for counter in range(1, 101):
    if counter % 5 == 0:
        sum += counter

print("Sum:", sum)



numbers = [10, 20, 30, 40, 50]

value = 30
index = -1

for counter in range(len(numbers)):
    if numbers[counter] == value:
        index = counter
        break

print("Index:", index)
