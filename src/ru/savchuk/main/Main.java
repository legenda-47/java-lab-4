package ru.savchuk.main;

import ru.savchuk.generics.Box;
import ru.savchuk.generics.Storage;
import ru.savchuk.geometry.Point2D;
import ru.savchuk.geometry.Point3D;
import ru.savchuk.operations.Applier;
import ru.savchuk.operations.BoxPointHelper;
import ru.savchuk.operations.GenericOps;
import ru.savchuk.operations.Reducer;
import ru.savchuk.operations.Tester;

import java.util.*;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Выберите пункт: ", 0, 6);
            switch (choice) {
                case 1:
                    demoBox();
                    pause();
                    break;
                case 2:
                    demoStorage();
                    pause();
                    break;
                case 3:
                    demoPointBox();
                    pause();
                    break;
                case 4:
                    demoMapFilter();
                    pause();
                    break;
                case 5:
                    demoReduce();
                    pause();
                    break;
                case 6:
                    demoCollect();
                    pause();
                    break;
                case 0:
                    running = false;
                    break;
            }
        }
        SCANNER.close();
        System.out.println("Работа завершена.");
    }

    private static void printMenu() {
        System.out.println("\n=== Лабораторная №4: Обобщения ===");
        System.out.println("1. Задание 1.1 — Обобщенная коробка");
        System.out.println("2. Задание 1.2 — Хранилище без null");
        System.out.println("3. Задание 2 — Точка в коробке (маски типов)");
        System.out.println("4. Задание 3.1 и 3.2 — map и filter");
        System.out.println("5. Задание 3.3 — reduce (сокращение)");
        System.out.println("6. Задание 3.4 — collect (коллекционирование)");
        System.out.println("0. Выход");
    }

    private static void pause() {
        System.out.println("\nНажмите Enter...");
        SCANNER.nextLine();
    }

    private static int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Число должно быть от " + min + " до " + max);
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = SCANNER.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число.");
            }
        }
    }

    // 1.1
    private static void demoBox() {
        System.out.println("\n--- Задание 1.1: Обобщенная коробка ---");
        Box<Integer> box = new Box<>();
        System.out.println("Коробка пуста? " + box.isEmpty());

        int number = readInt("Введите целое число для размещения в коробке: ", Integer.MIN_VALUE, Integer.MAX_VALUE);
        box.put(number);
        System.out.println("В коробке: " + box + ", пуста? " + box.isEmpty());

        extractAndPrint(box);

        System.out.println("После извлечения: " + box + ", пуста? " + box.isEmpty());
    }

    private static void extractAndPrint(Box<Integer> box) {
        Integer value = box.get();
        System.out.println("Извлечено значение: " + value);
    }

    // 1.2
    private static void demoStorage() {
        System.out.println("\n--- Задание 1.2: Хранилище без null ---");
        Storage<Integer> s1 = new Storage<>(null, 0);
        Storage<Integer> s2 = new Storage<>(99, -1);
        Storage<String> s3 = new Storage<>(null, "default");
        Storage<String> s4 = new Storage<>("hello", "hello world");

        extractAndPrintStorage(s1);
        extractAndPrintStorage(s2);
        extractAndPrintStorage(s3);
        extractAndPrintStorage(s4);
    }

    private static <T> void extractAndPrintStorage(Storage<T> storage) {
        System.out.println("Хранилище " + storage + " -> извлечено: " + storage.get());
    }

    // 2
    private static void demoPointBox() {
        System.out.println("\n--- Задание 2: Коробка и трехмерная точка ---");
        double x = readDouble("Введите X для точки: ");
        double y = readDouble("Введите Y для точки: ");
        double z = readDouble("Введите Z для точки: ");
        Point3D point = new Point3D(x, y, z);

        Box<Point3D> box1 = new Box<>();
        Box<Point2D> box2 = new Box<>();
        Box<Object> box3 = new Box<>();

        BoxPointHelper.putPoint3D(box1, point);
        BoxPointHelper.putPoint3D(box2, point);
        BoxPointHelper.putPoint3D(box3, point);

        System.out.println("Box<Point3D>: " + box1.get());
        System.out.println("Box<Point2D>: " + box2.get());
        System.out.println("Box<Object>:  " + box3.get());
    }

    // 3.1 и 3.2
    private static void demoMapFilter() {
        System.out.println("\n--- Задание 3.1: map ---");
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<Integer> lengths = GenericOps.map(strings, String::length);
        System.out.println("Длины строк: " + lengths);

        List<Integer> nums = List.of(1, -3, 7);
        List<Integer> absNums = GenericOps.map(nums, Math::abs);
        System.out.println("Модули чисел: " + absNums);

        List<int[]> arrays = List.of(
                new int[]{3, 9, 2},
                new int[]{-5, -1, -10},
                new int[]{42}
        );
        Applier<int[], Integer> maxOfArray = arr -> Arrays.stream(arr).max().orElse(Integer.MIN_VALUE);
        List<Integer> maxes = GenericOps.map(arrays, maxOfArray);
        System.out.println("Максимумы массивов: " + maxes);

        System.out.println("\n--- Задание 3.2: filter ---");
        Tester<String> lengthAtLeast3 = s -> s.length() >= 3;
        System.out.println("Строки длиной >= 3: " + GenericOps.filter(strings, lengthAtLeast3));

        // Отфильтровываем положительные (оставляем <= 0)
        Tester<Integer> notPositive = v -> v <= 0;
        System.out.println("Без положительных (оставлены <= 0): " + GenericOps.filter(nums, notPositive));

        Tester<int[]> noPositiveElements = arr -> {
            for (int v : arr) {
                if (v > 0) return false;
            }
            return true;
        };
        List<int[]> filteredArrays = GenericOps.filter(arrays, noPositiveElements);
        System.out.println("Массивы без положительных элементов:");
        for (int[] arr : filteredArrays) {
            System.out.println("  " + Arrays.toString(arr));
        }
    }

    // 3.3
    private static void demoReduce() {
        System.out.println("\n--- Задание 3.3: reduce ---");
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        Reducer<String> concat = (acc, s) -> acc.isEmpty() ? s : acc + " " + s;
        System.out.println("Склеенная строка: " + GenericOps.reduce(strings, "", concat));

        List<Integer> nums = List.of(1, -3, 7);
        Reducer<Integer> sum = Integer::sum;
        System.out.println("Сумма чисел: " + GenericOps.reduce(nums, 0, sum));

        List<List<Integer>> listOfLists = List.of(
                List.of(1, 2),
                List.of(3, 4, 5),
                List.of(6)
        );
        List<Integer> sizes = GenericOps.map(listOfLists, List::size);
        int totalElements = GenericOps.reduce(sizes, 0, Integer::sum);
        System.out.println("Общее количество элементов: " + totalElements);

        // Проверка пустого списка
        System.out.println("Сумма пустого списка (безопасно): "
                + GenericOps.reduce(List.of(), 0, Integer::sum));
    }

    // 3.4
    private static void demoCollect() {
        System.out.println("\n--- Задание 3.4: collect ---");

        // 1. Положительные и отрицательные
        List<Integer> nums = List.of(1, -3, 7);
        List<List<Integer>> split = GenericOps.collect(
                nums,
                () -> {
                    List<List<Integer>> res = new ArrayList<>();
                    res.add(new ArrayList<>()); // положительные
                    res.add(new ArrayList<>()); // неположительные
                    return res;
                },
                (res, v) -> {
                    if (v > 0) res.get(0).add(v);
                    else res.get(1).add(v);
                }
        );
        System.out.println("Разбиение на положительные и отрицательные: " + split);

        // 2. Группировка строк по длине
        List<String> words = List.of("qwerty", "asdfg", "zx", "qw");
        Map<Integer, List<String>> grouped = GenericOps.collect(
                words,
                LinkedHashMap::new,
                (map, s) -> map.computeIfAbsent(s.length(), k -> new ArrayList<>()).add(s)
        );
        System.out.println("Группировка по длине: " + grouped);

        // 3. Уникальные строки (Set)
        List<String> dupWords = List.of("qwerty", "asdfg", "qwerty", "qw");
        Set<String> unique = GenericOps.collect(
                dupWords,
                LinkedHashSet::new,
                Set::add
        );
        System.out.println("Уникальные строки (Set): " + unique);
    }
}