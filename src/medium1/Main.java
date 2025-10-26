package medium1;

import java.io.*;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        File in = new File("medium1.txt");
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(in)))) {
            Map<String, Integer> wordCount = new HashMap<>();
            bufferedReader.lines().forEach(x -> {
                String[] words = x.split("[ :;,.«!—»]");
                for (String word : words) {
                    word = word.toLowerCase();

                    if (!word.isEmpty()) {
                        if (wordCount.containsKey(word)) {
                            wordCount.put(word, wordCount.get(word) + 1);
                        } else {
                            wordCount.put(word, 1);
                        }
                    }
                }
            });
            for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
                System.out.println(entry.getKey() + " [" + entry.getValue() + "]");
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
