package org.rrgames.math.statistics;

/**
 * Represents a percentage and provides common percentage calculations.
 * The stored value is expressed in percentage points, so {@code 25.0} means 25%.
 */
public class Percentile {

    /** The represented percentage, in percentage points. */
    public double percentile;

    /**
     * Creates a percentage from either percentage points or a fractional value.
     *
     * @param percentile the percentage, or fraction when {@code isInteger} is false
     * @param isInteger {@code true} when the input is already in percentage points;
     *                  {@code false} when the input is a fraction such as {@code 0.25}
     * @throws IllegalArgumentException if the input is not finite
     */
    public Percentile(Double percentile, boolean isInteger) {
        if (percentile == null || !Double.isFinite(percentile)) {
            throw new IllegalArgumentException("Percentile must be a finite number.");
        }
        this.percentile = isInteger ? percentile : percentile * 100;
        if (!Double.isFinite(this.percentile)) {
            throw new IllegalArgumentException("Percentile must be a finite number.");
        }
    }

    /**
     * Returns the percentage in percentage points.
     *
     * @return the represented percentage
     */
    public double getPercentile() {
        return percentile;
    }

    /**
     * Sets the percentage from a fractional value, such as {@code 0.25} for 25%.
     *
     * @param percentile the fractional percentage value
     * @throws IllegalArgumentException if the input is not finite
     */
    public void setPercentile(double percentile) {
        if (!Double.isFinite(percentile)) {
            throw new IllegalArgumentException("Percentile must be a finite number.");
        }
        this.percentile = percentile * 100;
        if (!Double.isFinite(this.percentile)) {
            throw new IllegalArgumentException("Percentile must be a finite number.");
        }
    }

    /**
     * Calculates what percentage {@code value} is of {@code max}.
     *
     * @param max the total value
     * @param value the partial value
     * @return the percentage represented by {@code value}
     * @throws IllegalArgumentException if either input is not finite or {@code max} is zero
     */
    public static Percentile get(double max, double value) {
        if (!Double.isFinite(max) || !Double.isFinite(value) || max == 0.0) {
            throw new IllegalArgumentException("Inputs must be finite and maximum value cannot be zero.");
        }
        return new Percentile(value / max, false);
    }

    /**
     * Calculates the absolute value represented by a percentage of {@code max}.
     *
     * @param max the total value
     * @param percentile the percentage to apply
     * @return the corresponding partial value
     * @throws IllegalArgumentException if {@code max} or {@code percentile} is not finite,
     *         or if {@code percentile} is {@code null}
     */
    public static Double get(double max, Percentile percentile) {
        if (!Double.isFinite(max) || percentile == null || !Double.isFinite(percentile.getPercentile())) {
            throw new IllegalArgumentException("A finite maximum and percentile are required.");
        }
        return max * (percentile.getPercentile() / 100);
    }

    /**
     * Calculates the total value when a partial {@code value} and its percentage are known.
     *
     * @param percentile the percentage represented by {@code value}
     * @param value the partial value
     * @return the total value
     * @throws IllegalArgumentException if {@code value} is not finite, or if {@code percentile}
     *         is {@code null}, not finite, or zero
     */
    public static Double get(Percentile percentile, double value) {
        if (!Double.isFinite(value) || percentile == null || !Double.isFinite(percentile.getPercentile())
                || percentile.getPercentile() == 0.0) {
            throw new IllegalArgumentException("A finite, non-zero percentile is required.");
        }
        return value / (percentile.getPercentile() / 100);
    }

    /**
     * Returns a readable representation of this percentage.
     *
     * @return the percentage followed by a percent sign
     */
    @Override
    public String toString() {
        return percentile + " %";
    }
}
