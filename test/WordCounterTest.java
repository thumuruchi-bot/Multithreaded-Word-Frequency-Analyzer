

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Map;

public class WordCounterTest {

    @Test
    public void testWordCount() {

        String text = "Hello hello World world world!";

        Map<String, Integer> result =
                WordCounter.countWords(text);

        assertEquals(2, result.get("hello"));
        assertEquals(3, result.get("world"));
    }

    @Test
    public void testIgnorePunctuation() {

        String text = "Java, Java! Python.";

        Map<String, Integer> result =
                WordCounter.countWords(text);

        assertEquals(2, result.get("java"));
        assertEquals(1, result.get("python"));
    }

    @Test
    public void testIgnoreCase() {

        String text = "APPLE apple Apple";

        Map<String, Integer> result =
                WordCounter.countWords(text);

        assertEquals(3, result.get("apple"));
    }
}
