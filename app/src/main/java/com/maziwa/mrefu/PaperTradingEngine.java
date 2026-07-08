package com.maziwa.mrefu;

import java.util.Random;

public class PaperTradingEngine {
    private final Random random = new Random();
    private double balance;
    private double lastSignalScore;

    public PaperTradingEngine(double initialBalance) {
        this.balance = initialBalance;
    }

    public String runCycle() {
        double volatility = 0.01 + random.nextDouble() * 0.02;
        double trendBias = random.nextDouble() * 0.004;
        double score = 0.25 + volatility + trendBias;
        double riskMultiplier = Math.max(0.05, 1.0 - score);
        double movement = (random.nextDouble() - 0.5) * balance * 0.002 * riskMultiplier;

        if (score > 0.45) {
            balance += Math.abs(movement);
        } else {
            balance += -Math.abs(movement);
        }

        lastSignalScore = score;
        return String.format(
                "Paper-trading cycle\nBalance: %.2f\nSignal score: %.2f\nRisk posture: %s",
                balance,
                lastSignalScore,
                score > 0.45 ? "growth-friendly" : "defensive"
        );
    }

    public double getBalance() {
        return balance;
    }
}
