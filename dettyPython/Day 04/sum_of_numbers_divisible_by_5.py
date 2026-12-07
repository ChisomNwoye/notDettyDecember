number = 100
sum = 0

for count in range(1, number + 1):

    if count % 5 == 0:
        sum += count
        print(count, end=" ")

print()
print("Sum:", sum)
