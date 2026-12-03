def checknumbers(numbers):

    

    for counter in range(len(numbers)):

        if numbers[counter] % 2 == 0:
            numbers[counter] = True
        else:
            numbers[counter] = False

    return numbers


numbers = [2, 7, 9, 25, 31]

answer = checknumbers(numbers)

print(answer)
