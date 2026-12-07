def merge_arrays(first_array, second_array):

    merged_array = [0] * (len(first_array) + len(second_array))

    position = 0

    for count in range(len(first_array)):

        merged_array[position] = first_array[count]
        position += 1

    for count in range(len(second_array)):

        merged_array[position] = second_array[count]
        position += 1

    for count in range(len(merged_array)):

        for next_count in range(count + 1, len(merged_array)):

            if merged_array[count] > merged_array[next_count]:

                temp = merged_array[count]
                merged_array[count] = merged_array[next_count]
                merged_array[next_count] = temp

    return merged_array


first_array = [9, 2, 10]
second_array = [7, 3, 5]

result = merge_arrays(first_array, second_array)

for count in range(len(result)):

    print(result[count], end=" ")
