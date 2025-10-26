package easy;

import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

public class PrintExample {

    public static void main(String[] args) throws FileNotFoundException {

        PrintWriter printWriter = new PrintWriter("date.txt");
        printWriter.print(LocalDateTime.now());
        printWriter.close();

    }
}
