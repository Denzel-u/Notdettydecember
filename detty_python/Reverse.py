numbers = [10, 20, 30, 40, 50]

start = 0
end = len(numbers) - 1

while start < end:
    temp = numbers[start]

    numbers[start] = numbers[end]
    numbers[end] = temp

    start += 1
    end -= 1

print(numbers)
