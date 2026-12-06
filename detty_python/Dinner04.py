def merge_arrays(array1, array2):

    result = []

    counter1 = 0
    counter2 = 0

    while counter1 < len(array1) and counter2 < len(array2):

        if array1[counter1] < array2[counter2]:
            result.append(array1[counter1])
            counter1 += 1
        else:
            result.append(array2[counter2])
            counter2 += 1

    while counter1 < len(array1):
        result.append(array1[counter1])
        counter1 += 1

    while counter2 < len(array2):
        result.append(array2[counter2])
        counter2 += 1

    return result


array1 = [1, 3, 5, 7]
array2 = [2, 4, 6, 8]

merged = merge_arrays(array1, array2)

print(merged)
