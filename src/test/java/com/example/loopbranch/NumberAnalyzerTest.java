package com.example.loopbranch;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberAnalyzerTest {
    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void shouldReturnEmptyForNonPositiveInput() {
        assertEquals("", analyzer.buildFizzBuzzSequence(0));
        assertEquals("", analyzer.buildFizzBuzzSequence(-5));
    }

    @Test
    void shouldBuildFizzBuzzSequenceForFifteen() {
        String expected = "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz";
        assertEquals(expected, analyzer.buildFizzBuzzSequence(15));
    }

    @Test
    void shouldUseFizzOnlyForThreeAndMultiplesOfThree() {
        String expected = "1 2 Fizz";
        assertEquals(expected, analyzer.buildFizzBuzzSequence(3));
    }
}
