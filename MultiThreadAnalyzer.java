
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MultiThreadAnalyzer {

    public static Map<String, Integer> analyze(List<Path> files)
            throws Exception {

        Map<String, Integer> totalCounts = new HashMap<>();

        if (files.isEmpty()) {
            return totalCounts;
        }

        ExecutorService executor =
                Executors.newFixedThreadPool(
                        Math.min(files.size(),
                                Runtime.getRuntime().availableProcessors())
                );

        try {
            List<Future<Map<String, Integer>>> futures =
                    new ArrayList<>();

            for (Path file : files) {

                Callable<Map<String, Integer>> task = () -> {
                    String text = Files.readString(file);
                    return WordCounter.countWords(text);
                };

                futures.add(executor.submit(task));
            }

            for (Future<Map<String, Integer>> future : futures) {

                Map<String, Integer> fileCounts = future.get();

                for (Map.Entry<String, Integer> entry
                        : fileCounts.entrySet()) {

                    totalCounts.merge(
                            entry.getKey(),
                            entry.getValue(),
                            Integer::sum
                    );
                }
            }

        } finally {
            executor.shutdown();
        }

        return totalCounts;
    }
}
