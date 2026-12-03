print("Enter Number: ")
number = int(input())

factor_count = 0

for count in range(1, number + 1):

    if number % count == 0:
        factor_count += 1


if factor_count == 2:
    print(number, "is a prime Number.")
else:
    print(number, "is not a prime Number.")


print("Prime numbers between 1 and", number, ":")

for count in range(1, number + 1):

    prime_factor_count = 0

    for divisor in range(1, count + 1):

        if count % divisor == 0:
            prime_factor_count += 1

    if prime_factor_count == 2:
        print(count, end=" ")
