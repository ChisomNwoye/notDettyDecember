balance = 1000

while True:

    print("\n===== ATM MENU =====")
    print("1. Deposit")
    print("2. Withdraw")
    print("3. Check Balance")
    print("4. Exit")

    choice = int(input("\nEnter your choice: "))

    if choice == 1:

        amount = int(input("Enter amount to deposit: "))

        if amount > 0:
            balance = balance + amount
            print("Deposit successful!")
            print("New Balance:", balance)

        else:
            print("Invalid deposit amount!")

    elif choice == 2:

        amount = int(input("Enter amount to withdraw: "))

        if amount <= 0:
            print("Invalid withdrawal amount!")

        elif amount > balance:
            print("Insufficient funds!")

        else:
            balance = balance - amount
            print("Withdrawal successful!")
            print("Remaining Balance:", balance)

    elif choice == 3:

        print("Your Current Balance is:", balance)

    elif choice == 4:

        print("Thank you for using our ATM!")
        break

    else:

        print("Invalid choice! Please select 1-4.")
