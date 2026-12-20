package org.rrgames.math.geometry.objects;

import org.rrgames.math.geometry.GeometricalObject;

/**
 * A rectangle whose side lengths are named {@code a} and {@code b}.
 */
public class Rectangle implements GeometricalObject {

    /** {@inheritDoc} */
    @Override
    public String getAreaFormula() {
        return "a * b";
    }

    /** {@inheritDoc} */
    @Override
    public String getPerimeterFormula() {
        return "2 * (a + b)";
    }
}
