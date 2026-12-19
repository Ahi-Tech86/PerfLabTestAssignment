import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static final int POINT_LIES_ON_THE_CIRCLE = 0;
    private static final int POINT_LIES_ON_THE_INSIDE = 1;
    private static final int POINT_LIES_ON_THE_OUTSIDE = 2;

    public static void main(String[] args) {
        String ellipseParametersFilePath = args[0];
        String pointsCoordinatesFilePath = args[1];

        Ellipse ellipse = readEllipseParameters(ellipseParametersFilePath);
        List<Point> pointList = readPointCoordinates(pointsCoordinatesFilePath);

        for (Point point : pointList) {
            int position = getPointPosition(ellipse, point);
            System.out.println(position);
        }
    }

    /*
        Уравнение эллипса:
            ((x-x0)^2) * b^2 + ((y-y0)^2) * a^2 = (a^2) * (b^2)
        где x0, y0 - координаты центра; a, b - радиусы эллипса; x, y - координаты точки
     */
    private static int getPointPosition(Ellipse ellipse, Point point) {
        BigDecimal xSubtraction = point.x().subtract(ellipse.getCenterX()); // x - x0
        BigDecimal ySubtraction = point.y().subtract(ellipse.getCenterY()); // y - y0
        BigDecimal a = ellipse.getRadiusA();
        BigDecimal b = ellipse.getRadiusB();

        // ((x-x0)^2) * b^2 + ((y-y0)^2) * a^2
        BigDecimal leftSide = xSubtraction.pow(2).multiply(b.pow(2))
                .add(ySubtraction.pow(2).multiply(a.pow(2)));

        // (a^2) * (b^2)
        BigDecimal rightSide = a.pow(2).multiply(b.pow(2));

        /*
            -1 значит меньше
            0 значит равно
            1 значит больше
         */
        int compare = leftSide.compareTo(rightSide);

        return switch (compare) {
            case -1 -> POINT_LIES_ON_THE_INSIDE;
            case 0 -> POINT_LIES_ON_THE_CIRCLE;
            case 1 -> POINT_LIES_ON_THE_OUTSIDE;
            default -> throw new IllegalStateException("Unexpected value: " + compare);
        };
    }

    private static Ellipse readEllipseParameters(String ellipseFilePath) {
        File file = new File(ellipseFilePath);
        List<BigDecimal> values = new ArrayList<>();

        try (BufferedReader bf = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = bf.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");
                for (String part : parts) {
                    values.add(new BigDecimal(part));
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        if (values.size() < 4) {
            throw new RuntimeException("Недостаточно параметров для эллипса");
        }

        return new Ellipse(
                values.get(0), values.get(1), values.get(2), values.get(3)
        );
    }

    private static List<Point> readPointCoordinates(String pointsFilePath) {
        List<Point> points = new ArrayList<>();
        File file = new File(pointsFilePath);

        try (BufferedReader bf = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = bf.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");

                if (parts.length != 2) {
                    throw new RuntimeException("Строка должна содержать ровно 2 значения");
                }

                try {
                    BigDecimal x = new BigDecimal(parts[0]);
                    BigDecimal y = new BigDecimal(parts[1]);
                    points.add(new Point(x, y));
                } catch (NumberFormatException e) {
                    throw new RuntimeException("Строка содержит нечисловые значения ", e);
                }
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return points;
    }
}