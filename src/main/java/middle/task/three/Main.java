package middle.task.three;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of(args.length > 0 ? args[0] : "src/main/resources/lines.txt");
        Path output = Path.of(args.length > 1 ? args[1] : "reversed.txt");
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())
                || Files.exists(output) && Files.isSameFile(input, output)) {
            throw new IllegalArgumentException("Укажите разные файлы.");
        }

        List<String> lines = new ArrayList<>(Files.readAllLines(input));
        if (args.length > 2 && args[2].equals("--words")) {
            lines.replaceAll(Main::reverseWords);
        } else {
            Collections.reverse(lines);
        }
        Files.write(output, lines);
        System.out.println("Результат записан в " + output);
    }

    private static String reverseWords(String line) {
        List<String> words = new ArrayList<>(List.of(line.strip().split("\\s+")));
        Collections.reverse(words);
        return String.join(" ", words);
    }
}
