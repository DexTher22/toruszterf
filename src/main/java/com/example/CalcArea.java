package com.example;

public class CalcArea {
    
    public static double Calculate(double radius, double centralDistance) {
        return 2 * Math.pow(Math.PI, 2) * centralDistance * Math.pow(radius, 2);
    }
}
