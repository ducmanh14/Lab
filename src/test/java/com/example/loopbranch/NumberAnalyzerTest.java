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
    void shouldReturnNormalNumberWhenNotFizzOrBuzz() {
        assertEquals("1", analyzer.buildFizzBuzzSequence(1));
        assertEquals("1 2 4", analyzer.buildFizzBuzzSequence(4));
    }

    @Test
    void shouldReturnFizzForMultiplesOfThreeOnly() {
        assertEquals("1 2 Fizz", analyzer.buildFizzBuzzSequence(3));
        assertEquals("1 2 Fizz 4 Fizz", analyzer.buildFizzBuzzSequence(6));
    }

    @Test
    void shouldReturnBuzzForMultiplesOfFiveOnly() {
        assertEquals("1 2 Fizz 4 Buzz", analyzer.buildFizzBuzzSequence(5));
        assertEquals("1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz", analyzer.buildFizzBuzzSequence(10));
    }

    @Test
    void shouldReturnFizzBuzzForMultiplesOfFifteen() {
        String expected = "1 2 Fizz 4 Buzz Fizz 7 8 Fizz Buzz 11 Fizz 13 14 FizzBuzz";
        assertEquals(expected, analyzer.buildFizzBuzzSequence(15));
    }
}
