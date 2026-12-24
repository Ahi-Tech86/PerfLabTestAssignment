import java.io.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Task2 {
    private static final int POINT_LIES_ON_THE_CIRCLE = 0;
    private static final int POINT_LIES_ON_THE_INSIDE = 1;
    private static final int POINT_LIES_ON_THE_OUTSIDE = 2;

    private static final int MAX_POINTS_QUANTITY = 100;

    public static void main(String[] args) {
        if (args.length != 2) {
            System.err.println("Передано не корректное количество аргументов");
            System.exit(1);
        }

        String ellipseParametersFilePath = args[0];
        String pointsCoordinatesFilePath = args[1];

        Ellipse ellipse = readEllipseParameters(ellipseParametersFilePath);
        List<Point2d> pointList = readPointCoordinates(pointsCoordinatesFilePath);

        for (Point2d point : pointList) {
            int position = getPointPosition(ellipse, point);
            System.out.println(position);
        }
    }

    /*
        Уравнение эллипса:
            ((x-x0)^2) * b^2 + ((y-y0)^2) * a^2 = (a^2) * (b^2)
        где x0, y0 - координаты центра; a, b - радиусы эллипса; x, y - координаты точки
     */
    private static int getPointPosition(Ellipse ellipse, Point2d point) {
        BigDecimal xSubtraction = point.x.subtract(ellipse.centerX); // x - x0
        BigDecimal ySubtraction = point.y.subtract(ellipse.centerY); // y - y0
        BigDecimal a = ellipse.radiusA;
        BigDecimal b = ellipse.radiusB;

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

        if (compare < 0) return POINT_LIES_ON_THE_INSIDE;
        if (compare > 0) return POINT_LIES_ON_THE_OUTSIDE;
        return POINT_LIES_ON_THE_CIRCLE;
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
            throw new IllegalArgumentException("Файл не был найден", e);
        } catch (IOException e) {
            throw new IllegalArgumentException("Произошла ошибка при чтении файла", e);
        }

        if (values.size() < 4) {
            throw new IllegalArgumentException("Недостаточно параметров для эллипса");
        }

        return new Ellipse(
                values.get(0), values.get(1), values.get(2), values.get(3)
        );
    }

    private static List<Point2d> readPointCoordinates(String pointsFilePath) {
        List<Point2d> points = new ArrayList<>();
        File file = new File(pointsFilePath);

        try (BufferedReader bf = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = bf.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");

                if (parts.length != 2) {
                    throw new IllegalArgumentException("Строка должна содержать ровно 2 значения");
                }

                try {
                    BigDecimal x = new BigDecimal(parts[0]);
                    BigDecimal y = new BigDecimal(parts[1]);
                    points.add(new Point2d(x, y));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Строка содержит нечисловые значения ", e);
                }
            }

        } catch (FileNotFoundException e) {
            throw new IllegalArgumentException("Файл не был найден", e);
        } catch (IOException e) {
            throw new IllegalArgumentException("Произошла ошибка при чтении файла", e);
        }

        if (points.isEmpty())
            throw new IllegalArgumentException("Файл должен содержать координаты хотя бы для одной точки");

        if (points.size() > MAX_POINTS_QUANTITY)
            throw new IllegalArgumentException("Файл содержит слишком много точек " + points.size());

        return points;
    }

    private static class Point2d {
        private final BigDecimal x;
        private final BigDecimal y;

        public Point2d(BigDecimal x, BigDecimal y) {
            this.x = x;
            this.y = y;
        }
    }

    private static class Ellipse {
        private final BigDecimal centerX;
        private final BigDecimal centerY;
        private final BigDecimal radiusA;
        private final BigDecimal radiusB;

        public Ellipse(BigDecimal centerX, BigDecimal centerY, BigDecimal radiusA, BigDecimal radiusB) {
            this.centerX = centerX;
            this.centerY = centerY;
            this.radiusA = radiusA;
            this.radiusB = radiusB;
        }
    }
}