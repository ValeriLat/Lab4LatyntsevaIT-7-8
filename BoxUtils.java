// задание 2-2
class BoxUtils {
    public static double findMaxValue(java.util.Collection<? extends Box<? extends Number>> boxes) {
        if (boxes == null || boxes.isEmpty()) {
            throw new IllegalArgumentException("Набор коробок не может быть пустым");
        }

        double max = Double.NEGATIVE_INFINITY;
        boolean found = false;

        for (Box<? extends Number> box : boxes) {
            if (box.isFull()) {
                Number number = box.get();
                if (number != null) {
                    double value = number.doubleValue();
                    if (value > max) {
                        max = value;
                        found = true;
                    }
                }
            }
        }

        if (!found) {
            throw new IllegalArgumentException("Ни одна коробка не содержит числа");
        }

        return max;
    }
}
