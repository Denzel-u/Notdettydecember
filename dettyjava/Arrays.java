public class Main {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        int value = 30;
        int index = -1;

        for (int counter = 0; counter < numbers.length; counter++) {
            if (numbers[counter] == value) {
                index = counter;
                break;
            }
        }

        System.out.println("Index = " + index);
    }
}
