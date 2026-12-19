import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int n1 = Integer.parseInt(args[0]);
        int m1 = Integer.parseInt(args[1]);
        int n2 = Integer.parseInt(args[2]);
        int m2 = Integer.parseInt(args[3]);

        String result = showPath(n1, m1) + showPath(n2, m2);
        System.out.println(result);
    }

    private static String showPath(int n, int step) {
        StringBuilder result = new StringBuilder();
        List<Integer> path = new ArrayList<>();
        List<Integer> circle = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            circle.add(i);
        }

        int pos = 0;
        boolean pathFound = false;

        while (!pathFound) {
            int start = circle.get(pos);
            path.add(start);

            int endPos = (pos + step - 1) % n;
            int end = circle.get(endPos);

            if (end == 1) {
                pathFound = true;
            } else {
                pos = endPos;
            }
        }

        path.forEach((num) -> result.append(num));
        return result.toString();
    }
}