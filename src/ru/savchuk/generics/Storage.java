package ru.savchuk.generics;

public class Storage<T> {
    private final T item;
    private final T defaultValue;

    public Storage(T item, T defaultValue) {
        this.item = item;
        this.defaultValue = defaultValue;
    }

    public T get() {
        return item != null ? item : defaultValue;
    }

    @Override
    public String toString() {
        return "Storage{item=" + item + ", default=" + defaultValue + "}";
    }
}