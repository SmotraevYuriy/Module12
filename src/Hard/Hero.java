package Hard;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Hero {

    private String name;
    private List<String> actions = new ArrayList<>();

    public Hero(String name) {
        this.name = name;
    }

    private void write(String line) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("heroesActions.txt"))) {
            actions.add(line);
            for (String action : actions) {
                writer.write(action);
                writer.newLine();
            }
        }
    }

    public void go(String to) throws IOException {
        String line = "Место, которое посетил " + name + ": " + to + ".";
        write(line);
    }

    public void eat(String meal) throws IOException {
        String line = "Еда, которую ел " + name + ": " + meal + ".";
        write(line);
    }

    public void talk(String somebody) throws IOException {
        String line = name + " говорил с: " + somebody + ".";
        write(line);
    }
}
