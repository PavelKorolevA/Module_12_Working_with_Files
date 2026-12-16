package hard.task;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;

import static java.nio.file.StandardOpenOption.APPEND;
import static java.nio.file.StandardOpenOption.CREATE;

public final class EventJournal implements AutoCloseable {
    private final BufferedWriter writer;

    public EventJournal(Path path) throws IOException {
        writer = Files.newBufferedWriter(path, CREATE, APPEND);
    }

    public void record(String name, String action, String detail) throws IOException {
        writer.write(LocalDateTime.now() + " | " + name + " | " + action + " | " + detail);
        writer.newLine();
    }

    @Override
    public void close() throws IOException {
        writer.close();
    }
}
