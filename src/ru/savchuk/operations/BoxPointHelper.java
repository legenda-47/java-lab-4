package ru.savchuk.operations;

import ru.savchuk.generics.Box;
import ru.savchuk.geometry.Point3D;

public class BoxPointHelper {

    public static void putPoint3D(Box<? super Point3D> box, Point3D point) {
        box.put(point);
    }

    @Override
    public String toString() {
        return "BoxPointHelper{}";
    }
}