package ru.savchuk.operations;

@FunctionalInterface
public interface Applier<T, P> {
    P apply(T value);
}