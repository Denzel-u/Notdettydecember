def second_largest(numbers):

    largest = numbers[0]
    second = None

    for number in numbers:

        if number > largest:
            second = largest
            largest = number

        elif number < largest:
            if second is None or number > second:
                second = number

    if second is None:
        raise ValueError("No second largest distinct number")

    return second


def count_negative(numbers):

    count = 0

    for number in numbers:

        if number < 0:
            count += 1

    return count


numbers = [10, 20, 30, 40, 50, -5, -10, -15]

print("Second largest:", second_largest(numbers))

print("Negative numbers:", count_negative(numbers))
