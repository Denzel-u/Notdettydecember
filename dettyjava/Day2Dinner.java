public class Day2Dinner {

    
    public static int secondLargest(int[] numbers) {
        return secondLargest(numbers, true);
    }

  
    public static int secondLargest(int[] numbers, boolean distinct) {

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int counter = 0; counter < numbers.length; counter++) {

            if (numbers[counter] > largest) {
                second = largest;
                largest = numbers[counter];
            }
            else if (numbers[counter] < largest &&
                     numbers[counter] > second) {
                second = numbers[counter];
            }
        }

        if (second == Integer.MIN_VALUE) {
            throw new IllegalArgumentException(
                "No second largest distinct number"
            );
        }

        return second;
    }

    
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

        int[] numbers = {10, 20, 30, 40, 50, -5, -10, -15};

        System.out.println("Second largest: " + secondLargest(numbers));

        System.out.println("Negative numbers: " + countNegative(numbers));
    }
}
