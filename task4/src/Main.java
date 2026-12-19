import java.io.*;

public class Main {
    public static void main(String[] args) {
        int[] array = readArrayFromFile(args[0]);
        int minimalStepCount = Integer.MAX_VALUE;

        for (int i = 0; i < array.length; i++) {
            int currentSteps = 0;

            for (int j = 0; j < array.length; j++) {
                currentSteps += Math.abs(array[i] - array[j]);
            }

            if (currentSteps < minimalStepCount) {
                minimalStepCount = currentSteps;
            }
        }

        if (minimalStepCount > 20) {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        } else {
            System.out.println(minimalStepCount);
        }
    }

    private static int[] readArrayFromFile(String filePath) {
        File file = new File(filePath);
        StringBuilder sb = new StringBuilder();
        String line;

        try (BufferedReader bf = new BufferedReader(new FileReader(file))) {
            while ((line = bf.readLine()) != null) {
                sb.append(line).append(" ");
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String[] strArray = sb.toString().split(" ");

        int[] array = new int[strArray.length];
        for (int i = 0; i < strArray.length; i++) {
            array[i] = Integer.parseInt(strArray[i]);
        }

        return array;
    }
}