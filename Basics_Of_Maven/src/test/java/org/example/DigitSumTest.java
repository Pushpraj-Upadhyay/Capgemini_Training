package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DigitSumTest {
    @ParameterizedTest
    @CsvSource ({"16, 8", "17, -1"})

    void Test(int input, int expected) {
        int actual = DigitSum.check(input);
        assertEquals(expected, actual);
    }
}
