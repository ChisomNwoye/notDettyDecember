
let prompt = require("prompt-sync")();

    
    let balance = 1000;
    let choice;
    let amount;

    do {

        console.log("\n===== ATM MENU =====");
        console.log("1. Deposit");
        console.log("2. Withdraw");
        console.log("3. Check Balance");
        console.log("4. Exit");

        choice = Number(prompt("\nEnter your choice: "));
        
        switch (choice) {

            case 1:
                amount = Number(prompt("Enter amount to deposit: "));
                    amount = inputCollector.nextInt();

                if (amount > 0) {
                    balance = balance + amount;
                    console.log("Deposit successful!");
                    console.log("New Balance: " + balance);
                } 
                else {
                    console.log("Invalid deposit amount!");
                    }
                    break;

            case 2:
                amount = Number(prompt("Enter amount to withdraw: "));
               
                if (amount <= 0) {
                    console.log("Invalid withdrawal amount!");
                    }
                else if (amount > balance) {
                        console.log("Insufficient funds!");
                    }
                else {
                        balance = balance - amount;
                        console.log("Withdrawal successful!");
                        console.log("Remaining Balance: " + balance);
                    }
                break;

                case 3:
                    console.log("Your Current Balance is: " + balance);
                    break;

                case 4:
                    console.log("Thank you for using our ATM!");
                    break;

                default:
                    console.log("Invalid choice! Please select 1-4.");
            }

        } 
        
        while (choice != 4);


