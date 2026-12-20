package org.rrgames.math.geometry.objects;

import org.rrgames.math.geometry.GeometricalObject;

/**
 * A triangle whose side lengths are named {@code a}, {@code b}, and {@code c}.
 */
public class Triangle implements GeometricalObject {
    /** {@inheritDoc} */
    @Override
    public String getAreaFormula() {
        return "sqrt(s * (s - a) * (s - b) * (s - c)), where s = (a + b + c) / 2";
    }

    /** {@inheritDoc} */
    @Override
    public String getPerimeterFormula() {
        return "a + b + c";
    }
}
