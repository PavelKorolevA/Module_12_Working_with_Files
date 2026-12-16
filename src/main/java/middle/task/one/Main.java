package middle.task.one;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

public class Main {
    private static final Pattern WORD = Pattern.compile("\\p{L}[\\p{L}\\p{M}]*");

    public static void main(String[] args) throws IOException {
        Path input = Path.of(args.length == 0 ? "src/main/resources/words.txt" : args[0]);
        Map<String, Long> counts = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        try (var reader = Files.newBufferedReader(input)) {
            String line;
            while ((line = reader.readLine()) != null) {
                var words = WORD.matcher(line);
                while (words.find()) {
                    counts.merge(words.group(), 1L, Long::sum);
                }
            }
        }

        counts.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .forEach(entry -> System.out.printf("%s — %d%n", entry.getKey(), entry.getValue()));
    }
}
