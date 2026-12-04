public class Divisible {
    public static void main(String[] args) {

        int sum = 0;

        for (int counter = 1; counter <= 100; counter++) {
            if (counter % 5 == 0) {
                sum = sum + counter;
            }
        }

        System.out.println("Sum = " + sum);
    }
}
