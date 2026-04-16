package com.newton.springai.tools;

import com.newton.springai.exception.MathCalculationException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Rounding and general number operation tools exposed to the AI agent.
 */
@Component
public class NumberTools {

    @Tool(description = "Round a number down to the nearest integer (floor)")
    public long floor(@ToolParam(description = "Number to floor") double value) {
        return (long) Math.floor(value);
    }

    @Tool(description = "Round a number up to the nearest integer (ceiling)")
    public long ceiling(@ToolParam(description = "Number to ceiling") double value) {
        return (long) Math.ceil(value);
    }

    @Tool(description = "Calculate the absolute value of a number (removes negative sign)")
    public double absoluteValue(@ToolParam(description = "Number to get the absolute value of") double value) {
        return Math.abs(value);
    }

    @Tool(description = "Calculate the square root of a non-negative number")
    public double squareRoot(@ToolParam(description = "Non-negative number to take the square root of") double value) {
        if (value < 0) {
            throw new MathCalculationException(
                    "Square root is undefined for negative numbers. Got: " + value);
        }
        return Math.sqrt(value);
    }

    @Tool(description = "Round a number to the nearest integer using standard rounding rules")
    public long round(@ToolParam(description = "Number to round") double value) {
        return Math.round(value);
    }
}
