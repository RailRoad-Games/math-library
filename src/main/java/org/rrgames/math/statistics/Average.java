package org.rrgames.math.statistics;

/**
 * Utility methods for calculating arithmetic averages.
 */
public final class Average {

    /**
     * Prevents instantiation of this utility class.
     */
    private Average() {}

    /**
     * Calculates the arithmetic mean of the supplied values.
     *
     * @param values the values to average
     * @return the arithmetic mean
     * @throws IllegalArgumentException if the array is {@code null}, empty, or contains {@code null}
     */
    public static Double get(Double... values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("At least one value is required.");
        }

        double sum = 0.0;
        for (Double value : values) {
            if (value == null) {
                throw new IllegalArgumentException("Values cannot contain null.");
            }
            sum += value;
        }
        return sum / values.length;
    }
}
