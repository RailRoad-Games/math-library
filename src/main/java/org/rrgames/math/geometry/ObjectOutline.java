package org.rrgames.math.geometry;

import java.util.Map;

import org.rrgames.math.geometry.objects.Circle;
import org.rrgames.math.geometry.objects.Rectangle;
import org.rrgames.math.geometry.objects.Triangle;

/**
 * Calculates perimeters (outlines) for the geometrical object types in this library.
 */
public final class ObjectOutline {

    /**
     * Prevents instantiation of this utility class.
     */
    private ObjectOutline() {}

    /**
     * Calculates the perimeter of a rectangle, circle, or triangle.
     * Rectangle dimensions use {@code a} and {@code b}; a circle uses radius
     * {@code r}; a triangle uses side lengths {@code a}, {@code b}, and {@code c}.
     *
     * @param object the geometrical object to calculate
     * @param variables the dimensions keyed by the names above
     * @return the calculated perimeter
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
            return 2.0 * (a + b);
        }

        if (object instanceof Circle) {
            double radius = GeometryInput.requireDimension(variables, "r", "Circle");
            return 2.0 * Math.PI * radius;
        }

        if (object instanceof Triangle) {
            double a = GeometryInput.requireDimension(variables, "a", "Triangle");
            double b = GeometryInput.requireDimension(variables, "b", "Triangle");
            double c = GeometryInput.requireDimension(variables, "c", "Triangle");
            GeometryInput.requireTriangle(a, b, c);
            return a + b + c;
        }

        throw new UnsupportedOperationException("Unknown geometrical object type.");
    }
}
