package ru.savchuk.operations;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class GenericOps {

    // 3.1 Функция (map)
    public static <T, P> List<P> map(List<T> source, Applier<T, P> applier) {
        List<P> result = new ArrayList<>();
        for (T item : source) {
            result.add(applier.apply(item));
        }
        return result;
    }

    // 3.2 Фильтр (filter)
    public static <T> List<T> filter(List<T> source, Tester<T> tester) {
        List<T> result = new ArrayList<>();
        for (T item : source) {
            if (tester.test(item)) {
                result.add(item);
            }
        }
        return result;
    }

    // 3.3 Сокращение (reduce) с защитой от пустого списка
    public static <T> T reduce(List<T> source, T identity, Reducer<T> reducer) {
        T accumulator = identity;
        for (T item : source) {
            accumulator = reducer.reduce(accumulator, item);
        }
        return accumulator;
    }

    // 3.4 Коллекционирование (collect)
    public static <T, P> P collect(
            List<T> source,
            Supplier<P> collectionFactory,
            BiConsumer<P, T> accumulator
    ) {
        P collection = collectionFactory.get();
        for (T item : source) {
            accumulator.accept(collection, item);
        }
        return collection;
    }

    @Override
    public String toString() {
        return "GenericOps{}";
    }
}