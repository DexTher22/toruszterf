package com.example;

import java.util.InputMismatchException;

public class Torus {
    
    public static double calcVolume(double radius, double centralDistance) {
        if(radius <= 0 || centralDistance <= 0) {
            throw new InputMismatchException();
        }
        double volume = 2 * Math.pow(Math.PI, 2) * centralDistance * Math.pow(radius, 2);
        return volume;
    }
}
