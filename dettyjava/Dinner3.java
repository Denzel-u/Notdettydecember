public class Dinner3 {
    public static void main(String[] args) {

        String sentence = "i love programming";

        String[] words = sentence.split(" ");

        int count = 0;

        for (int counter = 0; counter < words.length; counter++) {

            if (words[counter].length() > 5) {
                count++;
            }
        }

        System.out.println("Number of words: " + count);
    }
}
