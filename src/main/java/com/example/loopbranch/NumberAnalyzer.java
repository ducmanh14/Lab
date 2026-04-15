package com.example.loopbranch;

public class NumberAnalyzer {
    /**
     * Tạo chuỗi FizzBuzz từ 1 đến n.
     * Phương thức này chứa ít nhất một vòng lặp và một lệnh rẽ nhánh.
     */
    public String buildFizzBuzzSequence(int n) {
        if (n <= 0) {
            return "";
        }

        StringBuilder result = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            if (i % 15 == 0) {
                result.append("FizzBuzz");
            } else if (i % 3 == 0) {
                result.append("Fizz");
            } else if (i % 5 == 0) {
                result.append("Buzz");
            } else {
                result.append(i);
            }

            if (i < n) {
                result.append(" ");
            }
        }
        return result.toString();
    }
}
