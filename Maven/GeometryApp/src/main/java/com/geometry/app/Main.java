package com.geometry.app;

import com.geometry.core.*;
import com.geometry.utils.*;
import com.geometry.three.*;

public class Main {
    public static void main(String[] args) {
        Circle c = new Circle(5);

        Rectangle r = new Rectangle(10, 5);

        System.out.println("Circle Area=" + c.area());

        System.out.println("Rectangle Area=" + r.area());

        Shape large = ShapeComparator.larger(c, r);

        System.out.println("Largest=" + large.area());

        Cube cube = new Cube(4);
        
        System.out.println("Cube Volume=" + cube.volume());
    }
}