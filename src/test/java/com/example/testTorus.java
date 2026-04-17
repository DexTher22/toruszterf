/*
* File: testTorus.java
* Author: Magyar Márk 
* Copyright: 2026, Magyar Márk
* Group: Szoft I/N
* Date: 2026-04-17
* Github: https://github.com/DexTher22/toruszterf
* Licenc: MIT
*/

package com.example;

import java.util.InputMismatchException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class testTorus {
    
    @Test
    public void testCalcVolume_30_35() {
        double expected = 621785.07;
        double actual = Torus.calcVolume(30, 35);
        Assert.assertEquals(actual,expected, .01);
    }

    @Test
    public void testCalcVolume_12_47() {
        double expected = 133594.96;
        double actual = Torus.calcVolume(12, 47);
        Assert.assertEquals(actual, expected, .01);
    }

    @Test
    public void testCalcVolume_1_35() {
        double expected = 690.87;
        double actual = Torus.calcVolume(1, 35);
        Assert.assertEquals(actual, expected, .01);
    }

    @Test(expectedExceptions = InputMismatchException.class)
    public void testCalcVolume_0_30() {
        Torus.calcVolume(0, 30);
    }

    @Test(expectedExceptions = InputMismatchException.class)
    public void testCalcVolume_neg20_30() {
        Torus.calcVolume(-20, 30);
    }

    @Test(expectedExceptions = InputMismatchException.class)
    public void testCalcVolume_30_0() {
        Torus.calcVolume(30, 0);
    }

    @Test(expectedExceptions = InputMismatchException.class)
    public void testCalcVolume_30_neg20() {
        Torus.calcVolume(30, -20);
    }
}
