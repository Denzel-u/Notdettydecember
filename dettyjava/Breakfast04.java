public class Breakfast04 {
    public static void main(String[] args) {

        String word = "Denzel";

        for (int counter = 0; counter < word.length(); counter++) {

            if (counter % 2 == 0) {
                System.out.println(word.charAt(counter));
            }
        }
    }
}
