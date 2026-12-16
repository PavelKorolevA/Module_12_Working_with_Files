package hard.task;

import java.io.IOException;

public class Hero {
    private final String name;
    private final EventJournal journal;

    public Hero(String name, EventJournal journal) {
        this.name = name;
        this.journal = journal;
    }

    public void go(String to) throws IOException {
        journal.record(name, "Пошёл", to);
    }

    public void eat(String meal) throws IOException {
        journal.record(name, "Ел", meal);
    }

    public void talk(String person) throws IOException {
        journal.record(name, "Говорил", person);
    }
}
