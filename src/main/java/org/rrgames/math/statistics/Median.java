package org.rrgames.math.statistics;

import java.util.Arrays;

/**
 * Utility methods for calculating the median of a data set.
 */
public final class Median {

    /**
     * Prevents instantiation of this utility class.
     */
    private Median() {}

    /**
     * Calculates the median of the supplied values. For an even number of values,
     * the two central values are averaged. The supplied array is not modified.
     *
     * @param values the values whose median should be calculated
     * @return the median
     * @throws IllegalArgumentException if the array is {@code null}, empty, or contains {@code null}
     */
    public static Double get(Double... values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("At least one value is required.");
        }

        Double[] sortedValues = Arrays.copyOf(values, values.length);
        for (Double value : sortedValues) {
            if (value == null) {
                throw new IllegalArgumentException("Values cannot contain null.");
            }
        }
        Arrays.sort(sortedValues);

        int middle = sortedValues.length / 2;
        if (sortedValues.length % 2 == 0) {
            return Average.get(sortedValues[middle - 1], sortedValues[middle]);
        }
        return sortedValues[middle];
    }
}
