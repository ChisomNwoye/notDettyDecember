import java.util.Scanner;

public class GuessTheNumber {

    public static void main(String[] args) {

        Scanner inputCollector = new Scanner(System.in);

        int secretNumber = 25;
        int guess = 0;

        while (guess != secretNumber) {

            System.out.print("Guess the secret number: ");
            guess = inputCollector.nextInt();

            if (guess > secretNumber) {
                System.out.println("Too high! Try again.");
            }
            else if (guess < secretNumber) {
                System.out.println("Too low! Try again.");
            }
            else {
                System.out.println("Congratulations! You guessed correctly.");
            }
        }

        inputCollector.close();
    }
}
