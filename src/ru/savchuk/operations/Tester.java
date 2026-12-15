package ru.savchuk.operations;

@FunctionalInterface
public interface Tester<T> {
    boolean test(T value);
}