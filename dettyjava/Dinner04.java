public class Dinner04 {

    public static int[] mergeArrays(int[] array1, int[] array2) {

        int[] result = new int[array1.length + array2.length];

        int counter1 = 0;
        int counter2 = 0;
        int counter3 = 0;

        while (counter1 < array1.length && counter2 < array2.length) {

            if (array1[counter1] < array2[counter2]) {
                result[counter3] = array1[counter1];
                counter1++;
            } else {
                result[counter3] = array2[counter2];
                counter2++;
            }

            counter3++;
        }

        while (counter1 < array1.length) {
            result[counter3] = array1[counter1];
            counter1++;
            counter3++;
        }

        while (counter2 < array2.length) {
            result[counter3] = array2[counter2];
            counter2++;
            counter3++;
        }

        return result;
    }

    public static void main(String[] args) {

        int[] array1 = {1, 3, 5, 7};
        int[] array2 = {2, 4, 6, 8};

        int[] merged = mergeArrays(array1, array2);

        for (int counter = 0; counter < merged.length; counter++) {
            System.out.print(merged[counter] + " ");
        }
    }
}
