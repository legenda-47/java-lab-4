package ru.savchuk.generics;

public class Box<T> {
    private T item;
    private boolean occupied;

    public Box() {
        this.occupied = false;
    }

    public Box(T item) {
        this.item = item;
        this.occupied = true;
    }

    public void put(T item) {
        if (occupied) {
            throw new IllegalStateException("Коробка уже заполнена!");
        }
        this.item = item;
        this.occupied = true;
    }

    public T get() {
        if (!occupied) {
            return null;
        }
        T result = item;
        this.item = null;
        this.occupied = false;
        return result;
    }

    public boolean isEmpty() {
        return !occupied;
    }

    @Override
    public String toString() {
        return "Box{item=" + (occupied ? item : "пусто") + "}";
    }
}