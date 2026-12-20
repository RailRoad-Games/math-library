package org.rrgames.math.geometry;

import java.util.Map;

import org.rrgames.math.geometry.objects.Circle;
import org.rrgames.math.geometry.objects.Rectangle;
import org.rrgames.math.geometry.objects.Triangle;

/**
 * Calculates areas for the geometrical object types provided by this library.
 */
public final class ObjectArea {

    /**
     * Prevents instantiation of this utility class.
     */
    private ObjectArea() {}

    /**
     * Calculates the area of a rectangle, circle, or triangle.
     * Rectangle dimensions use {@code a} and {@code b}; a circle uses radius
     * {@code r}; a triangle uses side lengths {@code a}, {@code b}, and {@code c}.
     *
     * @param object the geometrical object to calculate
     * @param variables the dimensions keyed by the names above
     * @return the calculated area
     * @throws IllegalArgumentException if the object is null, a required dimension is
     *         missing or invalid, or the triangle sides are invalid
     * @throws UnsupportedOperationException if the object type is not supported
     */
    public static double calculate(GeometricalObject object, Map<String, Double> variables) {
        if (object == null) {
            throw new IllegalArgumentException("A geometrical object is required.");
        }

        if (object instanceof Rectangle) {
            double a = GeometryInput.requireDimension(variables, "a", "Rectangle");
            double b = GeometryInput.requireDimension(variables, "b", "Rectangle");
            return a * b;
        }

        if (object instanceof Circle) {
            double radius = GeometryInput.requireDimension(variables, "r", "Circle");
            return Math.PI * radius * radius;
        }

        if (object instanceof Triangle) {
            double a = GeometryInput.requireDimension(variables, "a", "Triangle");
            double b = GeometryInput.requireDimension(variables, "b", "Triangle");
            double c = GeometryInput.requireDimension(variables, "c", "Triangle");
            GeometryInput.requireTriangle(a, b, c);
            double semiperimeter = (a + b + c) / 2.0;
            return Math.sqrt(semiperimeter * (semiperimeter - a)
                    * (semiperimeter - b) * (semiperimeter - c));
        }

        throw new UnsupportedOperationException("Unknown geometrical object type.");
    }
}
