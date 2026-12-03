def checknumbers(numbers):

    results = []

    for counter in range(len(numbers)):

        if numbers[counter] % 2 == 0:
            results.append(True)
        else:
            results.append(False)

    return results


numbers = [10, 15, 20, 25, 30]

answer = checknumbers(numbers)

print(answer)
