import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        demonstrateBox(scanner);
        demonstrateMaxSearch(scanner);
        demonstrateComparable(scanner);
        demonstrateMap();
        demonstrateFilter();
        demonstrateReduce();
        demonstrateCollect();


        scanner.close();
    }

    private static void demonstrateBox(Scanner scanner) {
        System.out.println("=== Задание 1.1 ===");
        Box<Integer> integerBox = new Box<>();
        System.out.print("Введите целое число для помещения в коробку: ");
        int number = getIntegerInput(scanner);

        try {
            integerBox.put(number);
            System.out.println("Число " + number + " успешно помещено в коробку");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("Коробка заполнена: " + integerBox.isFull());

        Integer value = integerBox.get();
        if (value != null) {
            System.out.println("Извлеченное значение: " + value);
        }

        System.out.println("Коробка заполнена после извлечения: " + integerBox.isFull());
        System.out.println();
    }

    private static int getIntegerInput(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    private static void demonstrateMaxSearch(Scanner scanner) {
        System.out.println("=== Поиск максимума (задание 2.2) ===");

        List<Box<? extends Number>> boxes = new ArrayList<>();

        System.out.print("Сколько коробок с числами вы хотите создать? ");
        int count = getPositiveIntegerInput(scanner);

        for (int i = 0; i < count; i++) {
            System.out.println("\nКоробка " + (i + 1) + ":");
            System.out.println("Выберите тип числа:");
            System.out.println("1 - Целое число (Integer)");
            System.out.println("2 - Дробное число (Double)");
            System.out.println("3 - Дробное число (Float)");
            System.out.println("4 - Длинное целое (Long)");
            System.out.print("Ваш выбор: ");

            int choice = getChoiceInput(scanner, 1, 4);

            switch (choice) {
                case 1:
                    System.out.print("Введите целое число: ");
                    int intValue = getIntegerInput(scanner);
                    Box<Integer> intBox = new Box<>();
                    intBox.put(intValue);
                    boxes.add(intBox);
                    break;

                case 2:
                    System.out.print("Введите дробное число: ");
                    double doubleValue = getDoubleInput(scanner);
                    Box<Double> doubleBox = new Box<>();
                    doubleBox.put(doubleValue);
                    boxes.add(doubleBox);
                    break;

                case 3:
                    System.out.print("Введите дробное число (float): ");
                    float floatValue = getFloatInput(scanner);
                    Box<Float> floatBox = new Box<>();
                    floatBox.put(floatValue);
                    boxes.add(floatBox);
                    break;

                case 4:
                    System.out.print("Введите длинное целое число: ");
                    long longValue = getLongInput(scanner);
                    Box<Long> longBox = new Box<>();
                    longBox.put(longValue);
                    boxes.add(longBox);
                    break;
            }

            System.out.println("Число успешно добавлено в коробку!");
        }

        System.out.println("\nСодержимое всех коробок:");
        for (int i = 0; i < boxes.size(); i++) {
            System.out.println("Коробка " + (i + 1) + ": " + boxes.get(i));
        }

        try {
            double max = BoxUtils.findMaxValue(boxes);
            System.out.println("\nМаксимальное значение в коробках: " + max);
        } catch (Exception e) {
            System.out.println("Ошибка при поиске максимума: " + e.getMessage());
        }

        System.out.println();
    }

    private static int getPositiveIntegerInput(Scanner scanner) {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                if (value > 0) {
                    return value;
                } else {
                    System.out.print("Ошибка! Введите положительное число: ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    private static int getChoiceInput(Scanner scanner, int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.print("Ошибка! Введите число от " + min + " до " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите число: ");
            }
        }
    }

    private static double getDoubleInput(Scanner scanner) {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите дробное число: ");
            }
        }
    }

    private static float getFloatInput(Scanner scanner) {
        while (true) {
            try {
                return Float.parseFloat(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите дробное число: ");
            }
        }
    }

    private static long getLongInput(Scanner scanner) {
        while (true) {
            try {
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка! Введите целое число: ");
            }
        }
    }

    private static void demonstrateComparable(Scanner scanner) {
        System.out.println("=== Задание 1.3 ===");

        System.out.println("Сравнение целых чисел");
        int a = inputInt(scanner, "Введите первое число: ");
        int b = inputInt(scanner, "Введите второе число: ");

        IntComparable int1 = new IntComparable(a);
        IntComparable int2 = new IntComparable(b);

        System.out.println(int1 + " vs " + int2);
        int intComparison = int1.compare(int2);
        System.out.println(a + (intComparison > 0 ? " > " : intComparison < 0 ? " < " : " = ") + b);
        System.out.println("compare = " + intComparison);

        System.out.println("\nСравнение строк по длине");
        System.out.print("Введите первую строку: ");
        String s1 = scanner.nextLine();

        System.out.print("Введите вторую строку: ");
        String s2 = scanner.nextLine();

        StringLengthComparable str1 = new StringLengthComparable(s1);
        StringLengthComparable str2 = new StringLengthComparable(s2);

        System.out.println(str1 + " vs " + str2);
        int strComparison = str1.compare(str2);
        System.out.println(s1 + " (длина " + s1.length() + ")" +
                (strComparison > 0 ? " > " : strComparison < 0 ? " < " : " = ") +
                s2 + " (длина " + s2.length() + ")");
        System.out.println("compare = " + strComparison);

        System.out.println();
    }

    private static int inputInt(Scanner sc, String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка! Введите целое число.");
            }
        }
    }

    private static void demonstrateMap() {
        System.out.println("=== Задание 3.1 ===");

        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<Integer> lengths = Utils.map(strings, String::length);
        System.out.println("Длины строк: " + lengths);

        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> positiveNumbers = Utils.map(numbers, n -> n < 0 ? -n : n);
        System.out.println("Oтрицательные стали положительными, а положительные остались без изменений: " + positiveNumbers);

        List<int[]> arrays = List.of(new int[]{1, 5, 3}, new int[]{7, 2}, new int[]{0, -1, -2});
        List<Integer> maxValues = Utils.map(arrays, arr -> {
            int max = arr[0];
            for (int v : arr) if (v > max) max = v;
            return max;
        });
        System.out.println("Максимумы массивов: " + maxValues);
        System.out.println();
    }

    private static void demonstrateFilter() {
        System.out.println("=== Задание 3.2 ===");

        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<String> filteredStrings = FilterUt.filter(strings, s -> s.length() >= 3);
        System.out.println("Строки менее 3 символов: " + filteredStrings);

        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> negativeNumbers = FilterUt.filter(numbers, n -> n <= 0);
        System.out.println("Отрицательные числа: " + negativeNumbers);

        List<int[]> arrays = List.of(new int[]{-1, -2}, new int[]{0, -1}, new int[]{1, -2});
        List<int[]> nonPositiveArrays = FilterUt.filter(arrays, arr -> {
            for (int v : arr) if (v > 0) return false;
            return true;
        });
        System.out.println("Массивы, в которых нет ни одного положительного элемента: " + nonPositiveArrays.size());
        System.out.println();
    }

    private static void demonstrateReduce() {
        System.out.println("=== Задание 3.3 ===");

        List<String> strings = List.of("qwerty", "asdfg", "zx");
        String concatenated = ReduceUt.reduce(strings, String::concat, "");
        System.out.println("Склейка строк: " + concatenated);

        List<Integer> numbers = List.of(1, -3, 7);
        int sum = ReduceUt.reduce(numbers, Integer::sum, 0);
        System.out.println("Сумма чисел исходного списка: " + sum);

        List<List<Integer>> listOfLists = List.of(List.of(1, 2), List.of(3, 4, 5), List.of());
        int totalCount = ReduceUt.reduce(listOfLists, (a, b) -> {
            a.addAll(b);
            return a;
        }, new ArrayList<>()).size();
        System.out.println("Общее количество элементов во всех списках: " + totalCount);

        System.out.println();
    }

    private static void demonstrateCollect() {
        System.out.println("=== Задание 3.4 ===");

        List<Integer> numbers = List.of(1, -3, 7);
        Map<String, List<Integer>> splitNumbers = CollectUt.collect(
                numbers,
                list -> {
                    Map<String, List<Integer>> result = new HashMap<>();
                    result.put("Положительные", list.stream().filter(n -> n > 0).toList());
                    result.put("Отрицательные", list.stream().filter(n -> n < 0).toList());
                    return result;
                }
        );
        System.out.println("Разделение по знаку: " + splitNumbers);

        List<String> strings = List.of("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> byLength = CollectUt.collect(
                strings,
                list -> list.stream().collect(Collectors.groupingBy(String::length))
        );
        System.out.println("Разделение по длине строки: " + byLength);

        List<String> stringsWithDuplicates = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> uniqueStrings = CollectUt.collect(
                stringsWithDuplicates,
                HashSet::new
        );
        System.out.println("Строки без дубликатов: " + uniqueStrings);

        System.out.println();
    }
}