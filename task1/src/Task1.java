public class Task1 {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.err.println("Необходимо передать 4 аргумента: n1, m1, n2, m2");
            System.exit(1);
        }

        int n1, m1, n2, m2;
        try {
            n1 = Integer.parseInt(args[0]);
            m1 = Integer.parseInt(args[1]);
            n2 = Integer.parseInt(args[2]);
            m2 = Integer.parseInt(args[3]);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Передаваемые аргументы должны быть строго целочисленными", e);
        }

        System.out.println(showCommonPath(n1, m1, n2, m2));
    }

    private static String showCommonPath(int n1, int m1, int n2, int m2) {
        if (n1 <= 0 || m1 <= 0 || n2 <= 0 || m2 <= 0) {
            throw new IllegalArgumentException("Передаваемые аргументы n и m должны быть положительными и больше нуля");
        }

        StringBuilder firstPath = new StringBuilder();
        StringBuilder secondPath = new StringBuilder();

        int currentPos1 = 0;
        int currentPos2 = 0;

        int step1 = (m1 - 1) % n1;
        int step2 = (m2 - 1) % n2;

        boolean firstPathFound = false;
        boolean secondPathFound = false;

        while (!firstPathFound || !secondPathFound) {
            if (!firstPathFound) {
                firstPath.append(currentPos1 + 1);
                currentPos1 = (currentPos1 + step1) % n1;
                firstPathFound = currentPos1 == 0;
            }

            if (!secondPathFound) {
                secondPath.append(currentPos2 + 1);
                currentPos2 = (currentPos2 + step2) % n2;
                secondPathFound = currentPos2 == 0;
            }
        }

        return firstPath.append(secondPath).toString();
    }
}