def search_array(numbers, value):

    for index in range(len(numbers)):

        if numbers[index] == value:
            return index

    return -1


numbers = [10, 20, 30, 40, 50]

result = search_array(numbers, 90)

print("Index:", result)
