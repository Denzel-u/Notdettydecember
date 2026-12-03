import java.util.Scanner;

public class Prime {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        boolean isPrime = true;

        if (number <= 1) {
            isPrime = false;
        } else {
            for (int counter = 2; counter <= number / 2; counter++) {

                if (number % counter == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(number + " is a prime number");
        } else {
            System.out.println(number + " is not a prime number");
        }

        System.out.println("Prime numbers between 1 and " + number + ":");

        for (int currentNumber = 2; currentNumber <= number; currentNumber++) {

            boolean prime = true;

            for (int counter = 2; counter <= currentNumber / 2; counter++) {

                if (currentNumber % counter == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(currentNumber + " ");
            }
        }

    }
}
