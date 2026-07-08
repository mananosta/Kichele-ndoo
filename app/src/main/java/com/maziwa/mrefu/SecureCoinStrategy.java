package com.maziwa.mrefu;

import java.util.Arrays;
import java.util.List;

public class SecureCoinStrategy {
    private final List<String> watchedSymbols = Arrays.asList(
            "BTCUSDT",
            "ETHUSDT",
            "BNBUSDT",
            "SOLUSDT"
    );

    public List<String> getWatchedSymbols() {
        return watchedSymbols;
    }

    public String pickSafeSymbol(double btcTrend, double ethTrend, double bnbTrend, double solTrend) {
        double[] scores = {
                btcTrend,
                ethTrend,
                bnbTrend,
                solTrend
        };
        int bestIndex = 0;
        double bestScore = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > bestScore) {
                bestIndex = i;
                bestScore = scores[i];
            }
        }
        return watchedSymbols.get(bestIndex);
    }

    public String describeSelectionPolicy() {
        return "Prefer established, widely traded assets with strong liquidity and lower delisting risk. Avoid obscure or newly listed coins with weak support.";
    }
}
