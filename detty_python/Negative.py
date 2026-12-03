def count_negative(numbers):

    count = 0

    for counter in range(len(numbers)):

        if numbers[counter] < 0:
            count += 1

    return count


numbers = [10, -5, 20, -3, -8, 7, 0]

print("Negative numbers:", count_negative(numbers))
