package recapTask3;
/ZADACHA  3  UDACHEN  VARIANT
import java.util.*;

public class WordFrequencyAnalyzer1 {
    public static void main(String[] args) {
        String paragraph = "This is a test. This test is only a test!";
        int N = 3;

        // Step 1: Lowercase the paragraph
        paragraph = paragraph.toLowerCase();

        // Step 2: Replace non-letters with spaces (without regex)
        StringBuilder clean = new StringBuilder();
        for (int i = 0; i < paragraph.length(); i++) {
            char c = paragraph.charAt(i);
            if (Character.isLetter(c)) {
                clean.append(c);
            } else {
                clean.append(' ');
            }
        }

        // Step 3: Split into words (by space)
        String[] words = clean.toString().split(" ");

        // Step 4: Count word frequencies
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            if (!word.isEmpty()) {
                freq.put(word, freq.getOrDefault(word, 0) + 1);
            }
        }

        // Step 5: Sort and print top N
        List<Map.Entry<String, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> {
            int cmp = b.getValue().compareTo(a.getValue());
            return cmp != 0 ? cmp : a.getKey().compareTo(b.getKey());
        });

        System.out.println("Top " + N + " words:");
        for (int i = 0; i < Math.min(N, list.size()); i++) {
            System.out.println(list.get(i).getKey() + ": " + list.get(i).getValue());
        }
    }
}
