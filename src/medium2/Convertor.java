package medium2;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Convertor {

    public static void createNumbersFile() throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("numbers.txt"))) {
            for (int i = 1; i <= 100; i++) {
                writer.write(i + "\n");
            }
        }
    }

    public static void convertNumbersToWords() throws IOException {
        Map<Integer, String> numbersMap = createNumbersMap();

        try (BufferedReader reader = new BufferedReader(new FileReader("numbers.txt"));
             BufferedWriter writer = new BufferedWriter(new FileWriter("words.txt"))) {

            String line;
            while ((line = reader.readLine()) != null) {
                int number = Integer.parseInt(line.trim());
                String word = convertNumber(number, numbersMap);
                writer.write(word + "\n");
            }
        }
    }

    private static Map<Integer, String> createNumbersMap() {
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "один"); map.put(2, "два"); map.put(3, "три");
        map.put(4, "четыре"); map.put(5, "пять"); map.put(6, "шесть");
        map.put(7, "семь"); map.put(8, "восемь"); map.put(9, "девять");
        map.put(10, "десять"); map.put(11, "одиннадцать"); map.put(12, "двенадцать");
        map.put(13, "тринадцать"); map.put(14, "четырнадцать"); map.put(15, "пятнадцать");
        map.put(16, "шестнадцать"); map.put(17, "семнадцать"); map.put(18, "восемнадцать");
        map.put(19, "девятнадцать"); map.put(20, "двадцать");
        map.put(30, "тридцать"); map.put(40, "сорок");
        map.put(50, "пятьдесят"); map.put(60, "шестьдесят");
        map.put(70, "семьдесят"); map.put(80, "восемьдесят");
        map.put(90, "девяносто");
        return map;
    }

    private static String convertNumber(int number, Map<Integer, String> map) {
        if (number <= 20) {
            return map.get(number);
        } else if (number < 100) {
            int tens = (number / 10) * 10;
            int units = number % 10;
            if (units == 0) {
                return map.get(tens);
            } else {
                return map.get(tens) + " " + map.get(units);
            }
        } else {
            return "сто";
        }
    }
}
