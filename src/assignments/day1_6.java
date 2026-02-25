package assignments;

public class day1_6 {

	public static void main(String[] args) {
        String s = "helloWorldJava";
        String word = "";

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // New word starts when uppercase is found
            if (Character.isUpperCase(ch)) {

                // Reverse and print the previous word
                for (int j = word.length() - 1; j >= 0; j--) {
                    System.out.print(word.charAt(j));
                }
                System.out.println();

                // Reset word for new segment
                word = "";
            }

            // Add character to current word
            word += ch;
        }

        // Reverse and print the LAST word
        for (int j = word.length() - 1; j >= 0; j--) {
            System.out.print(word.charAt(j));
        }
    }
}
