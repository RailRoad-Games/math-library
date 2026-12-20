package org.rrgames.physics.dynamics;

/**
 * Utility methods for basic linear kinematics and momentum calculations.
 */
public final class Dynamics {

    /**
     * Prevents instantiation of this utility class.
     */
    private Dynamics() {}

    /**
     * Calculates velocity from distance and elapsed time using {@code v = s / t}.
     *
     * @param distance the travelled distance
     * @param time the elapsed time
     * @return the average velocity
     * @throws IllegalArgumentException if {@code time} is zero
     */
    public static double calculateVelocity(double distance, double time) {
        if (time == 0) {
            throw new IllegalArgumentException("Time cannot be zero.");
        }
        return distance / time;
    }

    /**
     * Calculates distance from velocity and elapsed time using {@code s = v * t}.
     *
     * @param velocity the velocity
     * @param time the elapsed time
     * @return the travelled distance
     */
    public static double calculateDistance(double velocity, double time) {
        return velocity * time;
    }

    /**
     * Calculates elapsed time from distance and velocity using {@code t = s / v}.
     *
     * @param distance the travelled distance
     * @param velocity the velocity
     * @return the elapsed time
     * @throws IllegalArgumentException if {@code velocity} is zero
     */
    public static double calculateTime(double distance, double velocity) {
        if (velocity == 0) {
            throw new IllegalArgumentException("Velocity cannot be zero.");
        }
        return distance / velocity;
    }

    /**
     * Calculates linear momentum using {@code p = m * v}.
     *
     * @param mass the object's mass
     * @param velocity the object's velocity
     * @return the linear momentum
     */
    public static double calculateMomentum(double mass, double velocity) {
        return mass * velocity;
    }

    /**
     * Calculates mass from momentum and velocity using {@code m = p / v}.
     *
     * @param momentum the linear momentum
     * @param velocity the object's velocity
     * @return the object's mass
     * @throws IllegalArgumentException if {@code velocity} is zero
     */
    public static double calculateMassFromMomentum(double momentum, double velocity) {
        if (velocity == 0) {
            throw new IllegalArgumentException("Velocity cannot be zero.");
        }
        return momentum / velocity;
    }

    /**
     * Calculates velocity from momentum and mass using {@code v = p / m}.
     *
     * @param momentum the linear momentum
     * @param mass the object's mass
     * @return the object's velocity
     * @throws IllegalArgumentException if {@code mass} is zero
     */
    public static double calculateVelocityFromMomentum(double momentum, double mass) {
        if (mass == 0) {
            throw new IllegalArgumentException("Mass cannot be zero.");
        }
        return momentum / mass;
    }
}
