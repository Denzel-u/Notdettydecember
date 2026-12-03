public class Negative {

    public static int countNegative(int[] numbers) {

        int count = 0;

        for (int counter = 0; counter < numbers.length; counter++) {

            if (numbers[counter] < 0) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        int[] numbers = {10, -5, 20, -3, -8, 7, 0};

        System.out.println("Negative numbers: " + countNegative(numbers));
    }
}
