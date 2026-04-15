package com.example.loopbranch;

public class App {
    public static void main(String[] args) {
        int maxNumber = 15;
        NumberAnalyzer analyzer = new NumberAnalyzer();
        String sequence = analyzer.buildFizzBuzzSequence(maxNumber);
        System.out.println("Kết quả FizzBuzz từ 1 đến " + maxNumber + ":");
        System.out.println(sequence);
    }
}
