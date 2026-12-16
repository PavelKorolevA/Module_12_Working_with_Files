package hard.task;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        Path path = Path.of(args.length == 0 ? "events.log" : args[0]);
        try (EventJournal journal = new EventJournal(path)) {
            Hero hero = new Hero("Васечкин", journal);
            hero.go("кино");
            hero.eat("суп");
            hero.talk("Петя");
        }
        System.out.println("Действия сохранены в " + path);
    }
}
