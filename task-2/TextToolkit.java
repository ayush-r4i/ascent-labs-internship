import java.util.Scanner;

public class TextToolkit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine().trim();

        if (sentence.isEmpty()) {
            System.out.println("You didn't enter any text.");
            sc.close();
            return;
        }

        // 1. Reverse the sentence
        String reversed = new StringBuilder(sentence).reverse().toString();

        // 2. Check if it's a palindrome (ignoring spaces, punctuation, and case)
        String cleaned = sentence.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String cleanedReversed = new StringBuilder(cleaned).reverse().toString();
        boolean isPalindrome = !cleaned.isEmpty() && cleaned.equals(cleanedReversed);

        // 3. Count the vowels
        int vowelCount = 0;
        String lower = sentence.toLowerCase();
        for (int i = 0; i < lower.length(); i++) {
            char ch = lower.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowelCount++;
            }
        }

        // 4. Find the longest word (stripping punctuation around words)
        String[] words = sentence.split("\\s+");
        String longestWord = "";
        for (String word : words) {
            String cleanWord = word.replaceAll("[^a-zA-Z0-9]", "");
            if (cleanWord.length() > longestWord.length()) {
                longestWord = cleanWord;
            }
        }

        // Display all four results together
        System.out.println("\n--- Text Analysis Results ---");
        System.out.println("Original      : " + sentence);
        System.out.println("Reversed      : " + reversed);
        System.out.println("Palindrome?   : " + (isPalindrome ? "Yes" : "No"));
        System.out.println("Vowel Count   : " + vowelCount);
        System.out.println("Longest Word  : " + (longestWord.isEmpty() ? "N/A" : longestWord));

        sc.close();
    }
}