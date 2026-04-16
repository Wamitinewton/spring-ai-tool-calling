package com.newton.springai.tools;

import com.newton.springai.exception.MathCalculationException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Logarithmic tool methods exposed to the AI agent.
 */
@Component
public class LogarithmicTools {

    @Tool(description = "Calculate the natural logarithm (base e) of a positive number")
    public double naturalLog(@ToolParam(description = "Positive number greater than 0") double value) {
        if (value <= 0) {
            throw new MathCalculationException(
                    "Natural logarithm is undefined for non-positive values. Got: " + value);
        }
        return Math.log(value);
    }

    @Tool(description = "Calculate the base-10 logarithm (common log) of a positive number")
    public double log10(@ToolParam(description = "Positive number greater than 0") double value) {
        if (value <= 0) {
            throw new MathCalculationException(
                    "Base-10 logarithm is undefined for non-positive values. Got: " + value);
        }
        return Math.log10(value);
    }

    @Tool(description = "Calculate the logarithm of a number using a specified base")
    public double logBase(
            @ToolParam(description = "Positive number greater than 0") double value,
            @ToolParam(description = "Logarithm base, must be positive and not equal to 1") double base) {
        if (value <= 0) {
            throw new MathCalculationException(
                    "Logarithm is undefined for non-positive values. Got: " + value);
        }
        if (base <= 0 || base == 1) {
            throw new MathCalculationException(
                    "Logarithm base must be positive and not equal to 1. Got base: " + base);
        }
        return Math.log(value) / Math.log(base);
    }
}
