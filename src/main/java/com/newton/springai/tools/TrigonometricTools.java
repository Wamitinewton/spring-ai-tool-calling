package com.newton.springai.tools;

import com.newton.springai.exception.MathCalculationException;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

/**
 * Trigonometric tool methods exposed to the AI agent.
 * All angle inputs are in degrees; inverse functions return degrees.
 */
@Component
public class TrigonometricTools {

    @Tool(description = "Calculate the sine of an angle given in degrees")
    public double sine(@ToolParam(description = "Angle in degrees") double degrees) {
        return Math.sin(Math.toRadians(degrees));
    }

    @Tool(description = "Calculate the cosine of an angle given in degrees")
    public double cosine(@ToolParam(description = "Angle in degrees") double degrees) {
        return Math.cos(Math.toRadians(degrees));
    }

    @Tool(description = "Calculate the tangent of an angle given in degrees")
    public double tangent(@ToolParam(description = "Angle in degrees") double degrees) {
        double radians = Math.toRadians(degrees);
        // tan is undefined at 90 + 180n degrees
        double cos = Math.cos(radians);
        if (Math.abs(cos) < 1e-10) {
            throw new MathCalculationException(
                    "Tangent is undefined at " + degrees + " degrees (cos approaches zero)");
        }
        return Math.tan(radians);
    }

    @Tool(description = "Calculate the arcsine (inverse sine) of a value. Returns the angle in degrees. Input must be between -1 and 1.")
    public double arcsine(@ToolParam(description = "Value between -1 and 1") double value) {
        if (value < -1 || value > 1) {
            throw new MathCalculationException(
                    "Arcsine input must be between -1 and 1, got: " + value);
        }
        return Math.toDegrees(Math.asin(value));
    }

    @Tool(description = "Calculate the arccosine (inverse cosine) of a value. Returns the angle in degrees. Input must be between -1 and 1.")
    public double arccosine(@ToolParam(description = "Value between -1 and 1") double value) {
        if (value < -1 || value > 1) {
            throw new MathCalculationException(
                    "Arccosine input must be between -1 and 1, got: " + value);
        }
        return Math.toDegrees(Math.acos(value));
    }

    @Tool(description = "Calculate the arctangent (inverse tangent) of a value. Returns the angle in degrees.")
    public double arctangent(@ToolParam(description = "Any real number") double value) {
        return Math.toDegrees(Math.atan(value));
    }
}
