package dtu.example;

import java.util.ArrayList;
import java.util.List;

public class StringCalculator {
    private int finalNumber;

    public int add(String numbers) {
        if (numbers == null || numbers.isEmpty()) {
            finalNumber = 0;
            return 0;
        }

        String delimiterRegex = "[,\n]";
        String numbersPart = numbers;

        // Handle custom delimiter syntax: //[delimiter]\n
        if (numbers.startsWith("//")) {
            int delimiterEndIndex = numbers.indexOf("\n");
            String delimiter = numbers.substring(2, delimiterEndIndex);
            delimiterRegex = java.util.regex.Pattern.quote(delimiter);
            numbersPart = numbers.substring(delimiterEndIndex + 1);
        }

        String[] parts = numbersPart.split(delimiterRegex);
        int sum = 0;
        List<Integer> negatives = new ArrayList<>();

        for (String part : parts) {
            int value = Integer.parseInt(part.trim());
            if (value < 0) {
                negatives.add(value);
            }
            sum += value;
        }

        if (!negatives.isEmpty()) {
            throw new IllegalArgumentException(
                    "negatives not allowed: " + negatives
            );
        }

        finalNumber = sum;
        return sum;
    }

    public int getFinalNumber() {
        return finalNumber;
    }
}
