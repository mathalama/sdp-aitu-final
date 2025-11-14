package dev.mathalama.strategy;

public class PointsGradingStrategy implements GradingStrategy {

    private final double maxPoints;

    public PointsGradingStrategy(double maxPoints) {
        this.maxPoints = maxPoints;
    }

    @Override
    public double calculate(double achieved, double total) {
        if (total == 0) {
            return 0;
        }
        double ratio = achieved / total;
        return ratio * maxPoints;
    }
}
