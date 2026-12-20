package org.rrgames.math.geometry;

import java.util.Map;

/**
 * Shared validation for dimensions passed to geometry calculations.
 */
final class GeometryInput {

    /**
     * Prevents instantiation of this utility class.
     */
    private GeometryInput() {}

    /**
     * Reads and validates one non-negative finite dimension from a variable map.
     *
     * @param variables the input variables
     * @param variable the required variable name
     * @param shape the shape name used in the error message
     * @return the validated dimension
     * @throws IllegalArgumentException if the map or value is missing, null, negative, or non-finite
     */
    static double requireDimension(Map<String, Double> variables, String variable, String shape) {
        if (variables == null) {
            throw new IllegalArgumentException("Variables are required for " + shape + " calculations.");
        }
        Double value = variables.get(variable);
        if (value == null || !Double.isFinite(value) || value < 0.0) {
            throw new IllegalArgumentException(
                    shape + " requires a finite, non-negative value for variable: " + variable);
        }
        return value;
    }

    /**
     * Checks that three positive side lengths satisfy the triangle inequality.
     *
     * @param a the first side length
     * @param b the second side length
     * @param c the third side length
     * @throws IllegalArgumentException if a side is zero or the sides cannot form a triangle
     */
    static void requireTriangle(double a, double b, double c) {
        if (a == 0.0 || b == 0.0 || c == 0.0
                || a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Side lengths must form a non-degenerate triangle.");
        }
    }
}
