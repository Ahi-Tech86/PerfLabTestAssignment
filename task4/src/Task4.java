import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Task4 {
    public static void main(String[] args) throws InvalidDataException {
        if (args.length != 1) {
            System.err.println("Передано некорректное количество параметров");
            System.exit(1);
        }

        List<Long> array = readArrayFromFile(args[0]);
        int minimalSteps = countSteps(array);

        if (minimalSteps == -1) {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        } else {
            System.out.println(minimalSteps);
        }
    }

    private static List<Long> readArrayFromFile(String filePath) throws InvalidDataException {
        List<Long> array = new ArrayList<>();

        try (BufferedReader bf = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = bf.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty()) continue;

                try {
                    array.add(Long.parseLong(line));
                } catch (NumberFormatException e) {
                    throw new InvalidDataException(
                            String.format("Строка %s (%s) не является целочисленным числом", lineNumber, line)
                    );
                }
            }

        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Файл не был найден или в качестве пути к файлу был передан путь к директории");
        } catch (IOException e) {
            throw new IllegalArgumentException("Ошибка ввода-вывода при чтении файла: " + e.getMessage());
        }

        return array;
    }

    private static int countSteps(List<Long> array) {
        List<Long> sortedArray = array.stream()
                .sorted()
                .toList();

        long median = sortedArray.get(sortedArray.size() / 2);

        int steps = 0;
        for (Long value : sortedArray) {
            if (steps > 20) return -1;

            steps += Math.abs(value - median);
        }
        return steps;
    }

    static class InvalidDataException extends Exception {
        InvalidDataException(String message) {
            super(message);
        }
    }
}