package org.rrgames.math.geometry.objects;

import org.rrgames.math.geometry.GeometricalObject;

/**
 * A circle whose radius is named {@code r}.
 */
public class Circle implements GeometricalObject {

    /** {@inheritDoc} */
    @Override
    public String getAreaFormula() {
        return "pi * r^2";
    }

    /** {@inheritDoc} */
    @Override
    public String getPerimeterFormula() {
        return "2 * pi * r";
    }
}
