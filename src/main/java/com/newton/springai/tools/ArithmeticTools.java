package com.newton.springai.tools;

import com.newton.springai.exception.MathCalculationException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Basic arithmetic tool methods exposed to the AI agent.
 */
@Component
public class ArithmeticTools {

    @Tool(description = "Add two numbers together")
    public double add(
            @ToolParam(description = "First number") double a,
            @ToolParam(description = "Second number") double b) {
        return a + b;
    }

    @Tool(description = "Subtract the second number from the first")
    public double subtract(
            @ToolParam(description = "Number to subtract from") double a,
            @ToolParam(description = "Number to subtract") double b) {
        return a - b;
    }

    @Tool(description = "Multiply two numbers together")
    public double multiply(
            @ToolParam(description = "First number") double a,
            @ToolParam(description = "Second number") double b) {
        return a * b;
    }

    @Tool(description = "Divide the first number by the second")
    public double divide(
            @ToolParam(description = "Dividend (number being divided)") double a,
            @ToolParam(description = "Divisor (number to divide by), must not be zero") double b) {
        if (b == 0) {
            throw new MathCalculationException("Division by zero is undefined");
        }
        return a / b;
    }

    @Tool(description = "Calculate the remainder (modulo) when dividing the first number by the second")
    public double modulo(
            @ToolParam(description = "Dividend") double a,
            @ToolParam(description = "Divisor, must not be zero") double b) {
        if (b == 0) {
            throw new MathCalculationException("Modulo by zero is undefined");
        }
        return a % b;
    }

    @Tool(description = "Raise a base number to a given exponent (base ^ exponent)")
    public double power(
            @ToolParam(description = "Base number") double base,
            @ToolParam(description = "Exponent") double exponent) {
        double result = Math.pow(base, exponent);
        if (Double.isNaN(result)) {
            throw new MathCalculationException(
                    "Power operation produced an undefined result for base=" + base + ", exponent=" + exponent);
        }
        return result;
    }
}
