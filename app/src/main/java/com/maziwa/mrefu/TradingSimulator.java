package com.maziwa.mrefu;

public class TradingSimulator {
    public static String runSimulation(double startingBalance, String strategy) {
        double balance = startingBalance;
        double peak = startingBalance;
        int winningDays = 0;
        int losingDays = 0;
        double risk = 0.01;

        for (int day = 1; day <= 7; day++) {
            double signal = strategy.equals("adaptive") ? 0.006 + (day % 3) * 0.001 : 0.003;
            double movement = signal * balance;
            balance += movement;
            if (movement >= 0) {
                winningDays++;
            } else {
                losingDays++;
            }
            peak = Math.max(peak, balance);
            risk = Math.min(0.02, risk + 0.001);
        }

        return "Paper-trading demo\n"
                + "Strategy: " + strategy + "\n"
                + "Starting balance: " + String.format("%.2f", startingBalance) + "\n"
                + "Ending balance: " + String.format("%.2f", balance) + "\n"
                + "Best balance: " + String.format("%.2f", peak) + "\n"
                + "Winning days: " + winningDays + "\n"
                + "Losing days: " + losingDays + "\n"
                + "Note: this is educational only and does not use real Binance funds.";
    }
}
