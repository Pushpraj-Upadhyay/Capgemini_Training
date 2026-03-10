package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomNumbersTest {
    @Test
    void Test1() {
        RandomNumbers obj = new RandomNumbers();
        int[] array = obj.generateRandomNumbers();

        assertEquals(10, array.length);
    }

    @Test
    void Test2() {
        RandomNumbers obj = new RandomNumbers();
        int[] array = obj.generateRandomNumbers();
    }
}
