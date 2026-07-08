package com.maziwa.mrefu;

import java.util.HashMap;
import java.util.Map;

public class Portfolio {
    private final Map<String, Position> positions = new HashMap<>();

    public static class Position {
        public final String symbol;
        public double quantity;
        public double entryPrice;
        public double marketPrice;

        public Position(String symbol, double quantity, double entryPrice) {
            this.symbol = symbol;
            this.quantity = quantity;
            this.entryPrice = entryPrice;
            this.marketPrice = entryPrice;
        }

        public double getValue() {
            return quantity * marketPrice;
        }

        public double getPnL() {
            return (marketPrice - entryPrice) * quantity;
        }
    }

    public void addPosition(String symbol, double quantity, double entryPrice) {
        positions.put(symbol, new Position(symbol, quantity, entryPrice));
    }

    public void updateMarketPrice(String symbol, double price) {
        Position p = positions.get(symbol);
        if (p != null) {
            p.marketPrice = price;
        }
    }

    public double getTotalValue() {
        double total = 0.0;
        for (Position p : positions.values()) {
            total += p.getValue();
        }
        return total;
    }

    public double getUnrealizedPnL() {
        double total = 0.0;
        for (Position p : positions.values()) {
            total += p.getPnL();
        }
        return total;
    }

    public double getRiskScore() {
        double exposure = getTotalValue();
        double pnl = getUnrealizedPnL();
        return Math.min(1.0, Math.max(0.0, (Math.abs(pnl) / Math.max(1.0, exposure))));
    }
}
