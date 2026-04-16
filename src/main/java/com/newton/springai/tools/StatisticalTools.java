package com.newton.springai.tools;

import com.newton.springai.exception.MathCalculationException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Statistical tool methods exposed to the AI agent.
 * All methods accept a comma-separated string of numbers to work around
 * tool-calling schema limitations with raw arrays.
 */
@Component
public class StatisticalTools {

    @Tool(description = "Calculate the mean (average) of a list of numbers provided as a comma-separated string, e.g. '4,7,2,9,1'")
    public double mean(@ToolParam(description = "Comma-separated list of numbers, e.g. '4,7,2,9,1'") String numbers) {
        double[] values = parseNumbers(numbers);
        double sum = 0;
        for (double v : values) sum += v;
        return sum / values.length;
    }

    @Tool(description = "Calculate the median (middle value) of a list of numbers provided as a comma-separated string, e.g. '4,7,2,9,1'")
    public double median(@ToolParam(description = "Comma-separated list of numbers, e.g. '4,7,2,9,1'") String numbers) {
        double[] values = parseNumbers(numbers);
        Arrays.sort(values);
        int mid = values.length / 2;
        return values.length % 2 == 0
                ? (values[mid - 1] + values[mid]) / 2.0
                : values[mid];
    }

    @Tool(description = "Find the mode (most frequently occurring value) of a list of numbers provided as a comma-separated string, e.g. '4,7,2,7,1'")
    public String mode(@ToolParam(description = "Comma-separated list of numbers, e.g. '4,7,2,7,1'") String numbers) {
        double[] values = parseNumbers(numbers);
        Map<Double, Integer> frequency = new HashMap<>();
        for (double v : values) {
            frequency.merge(v, 1, Integer::sum);
        }
        int maxFreq = frequency.values().stream().mapToInt(Integer::intValue).max().orElse(0);
        if (maxFreq == 1) {
            return "No mode — all values appear exactly once";
        }
        String modes = frequency.entrySet().stream()
                .filter(e -> e.getValue() == maxFreq)
                .map(e -> String.valueOf(e.getKey()))
                .sorted()
                .reduce((a, b) -> a + ", " + b)
                .orElse("none");
        return "Mode(s): " + modes + " (appears " + maxFreq + " times)";
    }

    @Tool(description = "Find the rank of a specific value within a dataset. Rank 1 = smallest. " +
            "Provide the target value and the dataset as a comma-separated string, e.g. dataset '3,7,1,9,5'")
    public String rank(
            @ToolParam(description = "The value to find the rank of") double value,
            @ToolParam(description = "Comma-separated list of numbers representing the dataset, e.g. '3,7,1,9,5'") String dataset) {
        double[] values = parseNumbers(dataset);
        boolean found = false;
        for (double v : values) {
            if (v == value) { found = true; break; }
        }
        if (!found) {
            throw new MathCalculationException(
                    "Value " + value + " was not found in the dataset: " + dataset);
        }
        Arrays.sort(values);
        int rank = 1;
        for (double v : values) {
            if (v == value) break;
            rank++;
        }
        return "The rank of " + value + " in the dataset is " + rank + " out of " + values.length;
    }

    @Tool(description = "Calculate the population variance of a list of numbers provided as a comma-separated string, e.g. '4,7,2,9,1'")
    public double variance(@ToolParam(description = "Comma-separated list of numbers, e.g. '4,7,2,9,1'") String numbers) {
        double[] values = parseNumbers(numbers);
        if (values.length < 2) {
            throw new MathCalculationException("Variance requires at least 2 numbers");
        }
        double mean = Arrays.stream(values).average().orElse(0);
        double sumSquaredDiffs = Arrays.stream(values)
                .map(v -> Math.pow(v - mean, 2))
                .sum();
        return sumSquaredDiffs / values.length;
    }

    @Tool(description = "Calculate the standard deviation of a list of numbers provided as a comma-separated string, e.g. '4,7,2,9,1'")
    public double standardDeviation(@ToolParam(description = "Comma-separated list of numbers, e.g. '4,7,2,9,1'") String numbers) {
        return Math.sqrt(variance(numbers));
    }

    // --- helper ---

    private double[] parseNumbers(String input) {
        if (input == null || input.isBlank()) {
            throw new MathCalculationException("Number list must not be empty");
        }
        String[] parts = input.split(",");
        if (parts.length == 0) {
            throw new MathCalculationException("Number list must not be empty");
        }
        double[] values = new double[parts.length];
        for (int i = 0; i < parts.length; i++) {
            String part = parts[i].trim();
            try {
                values[i] = Double.parseDouble(part);
            } catch (NumberFormatException e) {
                throw new MathCalculationException(
                        "Invalid number in list: '" + part + "'. Provide numbers separated by commas.");
            }
        }
        return values;
    }
}
