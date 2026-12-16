package easy.task;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

public class PrintExample {
    public static void main(String[] args) throws IOException {
        Path output = Path.of(args.length == 0 ? "result.txt" : args[0]);
        try (PrintWriter writer = new PrintWriter(Files.newBufferedWriter(output))) {
            writer.println(LocalDateTime.now());
            if (writer.checkError()) {
                throw new IOException("Не удалось записать дату в " + output);
            }
        }
        System.out.println("Дата записана в " + output);
    }
}
