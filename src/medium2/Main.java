package medium2;

import java.io.FileNotFoundException;
import java.io.IOException;

import static medium2.Convertor.convertNumbersToWords;
import static medium2.Convertor.createNumbersFile;

public class Main {
    public static void main(String[] args) {
        try {

            createNumbersFile();
            convertNumbersToWords();

            System.out.println("Преобразование завершено.");

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
