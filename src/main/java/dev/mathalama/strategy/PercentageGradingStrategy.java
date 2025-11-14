package dev.mathalama.strategy;

public class PercentageGradingStrategy implements GradingStrategy {

    @Override
    public double calculate(double achieved, double total) {
        if (total == 0) {
            return 0;
        }
        return (achieved / total) * 100.0;
    }
}
