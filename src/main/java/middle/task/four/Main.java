package middle.task.four;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Path input = Path.of(args.length > 0 ? args[0] : "src/main/resources/text-with-digits.txt");
        Path output = Path.of(args.length > 1 ? args[1] : "text-without-digits.txt");
        if (input.toAbsolutePath().normalize().equals(output.toAbsolutePath().normalize())
                || Files.exists(output) && Files.isSameFile(input, output)) {
            throw new IllegalArgumentException("Укажите разные файлы.");
        }

        String text = Files.readString(input);
        String cleaned = text.replaceAll("\\h+\\p{Nd}+(?=\\h+)", "").replaceAll("\\p{Nd}+", "");
        Files.writeString(output, cleaned);
        System.out.println("Результат записан в " + output);
    }
}
