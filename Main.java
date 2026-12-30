
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {

        Path folder = Path.of("books");

        if (!Files.isDirectory(folder)) {
            folder = Path.of(
                "virtualworks-java-programming-task-5",
                "sample_texts"
            );
        }

        if (!Files.isDirectory(folder)) {
            folder = Path.of("sample_texts");
        }

        List<Path> files = new ArrayList<>();

        try (var stream = Files.list(folder)) {
            stream.filter(Files::isRegularFile)
                  .filter(p -> p.toString().toLowerCase()
                          .endsWith(".txt"))
                  .sorted()
                  .forEach(files::add);
        }

        if (files.isEmpty()) {
            System.out.println("No text files found!");
            return;
        }

        System.out.println("Files found: " + files.size());

        Map<String, Integer> singleCounts = null;
        Map<String, Integer> multiCounts = null;

        long singleTotal = 0;
        long multiTotal = 0;

        for (int i = 1; i <= 3; i++) {

            long start = System.nanoTime();

            singleCounts = SingleThreadAnalyzer.analyze(files);

            long end = System.nanoTime();

            long singleTime = end - start;
            singleTotal += singleTime;

            start = System.nanoTime();

            multiCounts = MultiThreadAnalyzer.analyze(files);

            end = System.nanoTime();

            long multiTime = end - start;
            multiTotal += multiTime;

            System.out.println("\nRun " + i);
            System.out.println("Single-thread: "
                    + singleTime / 1_000_000.0 + " ms");

            System.out.println("Multi-thread: "
                    + multiTime / 1_000_000.0 + " ms");
        }

        System.out.println("\nAverage execution time:");

        double singleAverage = singleTotal / 3.0 / 1_000_000.0;
        double multiAverage = multiTotal / 3.0 / 1_000_000.0;

        System.out.println("Single-thread average: "
                + singleAverage + " ms");

        System.out.println("Multi-thread average: "
                + multiAverage + " ms");

        if (!singleCounts.equals(multiCounts)) {
            throw new IllegalStateException(
                    "Word counts do not match!"
            );
        }

        System.out.println("\nBoth versions produced identical counts!");

        if (multiAverage > 0) {
            System.out.println("Speed-up: "
                    + singleAverage / multiAverage + " times");
        }

        System.out.println("\nTop 20 Most Frequent Words:");

        List<Map.Entry<String, Integer>> topWords =
                singleCounts.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue()
                        .reversed()
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(20)
                .toList();

        for (Map.Entry<String, Integer> entry : topWords) {
            System.out.println(
                    entry.getKey() + " : " + entry.getValue()
            );
        }

        StringBuilder csv = new StringBuilder();
        csv.append("Word,Frequency\n");

        for (Map.Entry<String, Integer> entry : topWords) {
            csv.append(entry.getKey())
               .append(",")
               .append(entry.getValue())
               .append("\n");
        }

        Files.writeString(
                Path.of("word_frequency_results.csv"),
                csv.toString()
        );

        System.out.println("\nCSV file saved successfully!");
    }
}
