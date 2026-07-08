package com.maziwa.mrefu;

import java.util.ArrayList;
import java.util.List;

public class MarketSignalEngine {
    public static class Signal {
        public final String title;
        public final String detail;
        public final String action;
        public final double riskScore;

        public Signal(String title, String detail, String action, double riskScore) {
            this.title = title;
            this.detail = detail;
            this.action = action;
            this.riskScore = riskScore;
        }
    }

    public Signal evaluate(double price, double emaFast, double emaSlow, double volatility, double volumeChangePercent) {
        boolean trendUp = emaFast > emaSlow;
        boolean lowVolatility = volatility < 0.03;
        boolean volumeHealthy = volumeChangePercent > 0;

        if (trendUp && lowVolatility && volumeHealthy) {
            return new Signal(
                    "Trend-following setup",
                    "Momentum is constructive with moderate volatility and rising volume.",
                    "Consider a small position only if your risk budget allows it.",
                    0.32
            );
        }

        if (!trendUp && volatility > 0.05) {
            return new Signal(
                    "High-risk regime",
                    "Momentum is weakening and volatility is elevated.",
                    "Reduce exposure, hold cash, or avoid new entries.",
                    0.86
            );
        }

        return new Signal(
                "Range-bound market",
                "Price is moving sideways and conditions are mixed.",
                "Use small size, tight stops, or wait for a clearer signal.",
                0.54
        );
    }

    public List<Signal> getSuggestedStrategies() {
        List<Signal> strategies = new ArrayList<>();
        strategies.add(new Signal(
                "Dollar-cost averaging",
                "Enter in small increments during pullbacks to reduce timing risk.",
                "Use a fixed amount per step and avoid over-allocating.",
                0.25
        ));
        strategies.add(new Signal(
                "Momentum breakout",
                "Trade only when price breaks above resistance with volume confirmation.",
                "Place a stop-loss immediately below the breakout level.",
                0.45
        ));
        strategies.add(new Signal(
                "Mean reversion",
                "Consider a small counter-trend entry when price is stretched far from its average.",
                "Keep position size small and exit quickly if the move fails.",
                0.58
        ));
        return strategies;
    }
}
