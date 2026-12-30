
import java.util.HashMap;
import java.util.Map;

public class WordCounter {

    public static Map<String, Integer> countWords(String text) {

        Map<String, Integer> wordCounts = new HashMap<>();

        String[] words = text.toLowerCase()
                .replaceAll("[^a-z\\s]", " ")
                .split("\\s+");

        for (String word : words) {
            if (!word.isEmpty()) {
                wordCounts.merge(word, 1, Integer::sum);
            }
        }

        return wordCounts;
    }
}
