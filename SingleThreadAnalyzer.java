
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SingleThreadAnalyzer {

    public static Map<String, Integer> analyze(List<Path> files)
            throws IOException {

        Map<String, Integer> totalCounts = new HashMap<>();

        for (Path file : files) {

            String text = Files.readString(file);

            Map<String, Integer> fileCounts =
                    WordCounter.countWords(text);

            for (Map.Entry<String, Integer> entry
                    : fileCounts.entrySet()) {

                totalCounts.merge(
                        entry.getKey(),
                        entry.getValue(),
                        Integer::sum
                );
            }
        }

        return totalCounts;
    }
}
