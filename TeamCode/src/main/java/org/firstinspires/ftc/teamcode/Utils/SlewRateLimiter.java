package org.firstinspires.ftc.teamcode.Utils;

public class SlewRateLimiter {
    private final double rateLimit;
    private double prevVal;
    private long prevTime;


    public SlewRateLimiter(double rateLimit) {
        this.rateLimit = rateLimit;
        this.prevVal = 0;
        this.prevTime = System.nanoTime();
    }

    public double calculate(double input) {
        long currentTime = System.nanoTime();
        double elapsedTime = (currentTime - prevTime) / 1e9;
        prevTime = currentTime;

        double delta = input - prevVal;
        double maxStep = rateLimit * elapsedTime;

        if (Math.abs(delta) > maxStep) {
            prevVal += Math.signum(delta) * maxStep;
        } else {
            prevVal = input;
        }

        return prevVal;
    }

    public void reset(double value) {
        prevVal = value;
        prevTime = System.nanoTime();
    }
}