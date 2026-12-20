package org.rrgames.math.geometry;

/**
 * Describes a supported two-dimensional geometrical object.
 * Implementations expose formulas for documentation; area and perimeter
 * calculations are performed by {@link ObjectArea} and {@link ObjectOutline}.
 */
public interface GeometricalObject {

    /**
     * Returns a human-readable formula for the object's area.
     *
     * @return the area formula
     */
    String getAreaFormula();

    /**
     * Returns a human-readable formula for the object's perimeter.
     *
     * @return the perimeter formula
     */
    String getPerimeterFormula();
}
