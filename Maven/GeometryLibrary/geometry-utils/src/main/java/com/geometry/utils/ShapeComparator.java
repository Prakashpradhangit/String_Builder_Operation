package com.geometry.utils;

import com.geometry.core.Shape;

public class ShapeComparator {
    public static Shape larger(Shape s1, Shape s2) {
        return s1.area() > s2.area() ? s1 : s2;
    }
}