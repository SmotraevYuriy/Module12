package medium4;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("medium4In.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("medium4Out.txt"))) {
            List<String> words = new ArrayList<>();
            String line;
            while ((line = reader.readLine()) != null) {

                String result = line.replaceAll("\\d+", "");
                result = result.trim().replaceAll("\\s+", " ");
                result = result.replaceAll("\\s+(?=\\p{Punct})", "");
                writer.write(result);
                writer.newLine();
            }

            System.out.println("Преобразование завершено.");

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
