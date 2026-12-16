package middle.task.two;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Path numbers = Path.of(args.length > 0 ? args[0] : "numbers.txt");
        Path words = Path.of(args.length > 1 ? args[1] : "numbers-as-words.txt");
        if (numbers.toAbsolutePath().normalize().equals(words.toAbsolutePath().normalize())
                || Files.exists(numbers) && Files.exists(words) && Files.isSameFile(numbers, words)) {
            throw new IllegalArgumentException("Укажите разные файлы.");
        }

        try (var writer = Files.newBufferedWriter(numbers)) {
            for (int number = 1; number <= 100; number++) {
                writer.write(Integer.toString(number));
                writer.newLine();
            }
        }

        try (var reader = Files.newBufferedReader(numbers);
             var writer = Files.newBufferedWriter(words)) {
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(NumberWords.spell(Integer.parseInt(line)));
                writer.newLine();
            }
        }
        System.out.println("Результат записан в " + words);
    }
}
