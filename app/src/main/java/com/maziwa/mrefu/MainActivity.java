package com.maziwa.mrefu;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView statusView;
    private Portfolio portfolio;
    private MarketSignalEngine signalEngine;
    private SecureCoinStrategy secureCoinStrategy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        portfolio = new Portfolio();
        portfolio.addPosition("BTCUSDT", 0.01, 60000.0);
        portfolio.addPosition("ETHUSDT", 0.02, 3500.0);
        portfolio.updateMarketPrice("BTCUSDT", 62000.0);
        portfolio.updateMarketPrice("ETHUSDT", 3600.0);

        signalEngine = new MarketSignalEngine();
        secureCoinStrategy = new SecureCoinStrategy();
        statusView = findViewById(R.id.statusView);
        Button simulateButton = findViewById(R.id.simulateButton);
        Button strategyButton = findViewById(R.id.strategyButton);
        Button portfolioButton = findViewById(R.id.portfolioButton);
        Button signalButton = findViewById(R.id.signalButton);
        Button autoButton = findViewById(R.id.autoButton);

        simulateButton.setOnClickListener(v -> {
            String result = TradingSimulator.runSimulation(1000.0, "adaptive");
            updateStatus(result);
        });

        strategyButton.setOnClickListener(v -> updateStatus(
                "Suggested low-risk plan:\n"
                        + "- Use small position sizes\n"
                        + "- Favor diversified pairs\n"
                        + "- Avoid leverage and sudden withdrawals\n"
                        + "- Review signals each day and adjust carefully"
        ));

        portfolioButton.setOnClickListener(v -> {
            String summary = "Portfolio overview\n"
                    + "Total value: " + String.format("%.2f", portfolio.getTotalValue()) + "\n"
                    + "Unrealized PnL: " + String.format("%.2f", portfolio.getUnrealizedPnL()) + "\n"
                    + "Risk score: " + String.format("%.2f", portfolio.getRiskScore());
            updateStatus(summary);
        });

        signalButton.setOnClickListener(v -> {
            MarketSignalEngine.Signal signal = signalEngine.evaluate(62000.0, 62500.0, 61800.0, 0.02, 8.0);
            StringBuilder builder = new StringBuilder();
            builder.append("Adaptive signal\n")
                    .append("Title: ").append(signal.title).append("\n")
                    .append("Detail: ").append(signal.detail).append("\n")
                    .append("Action: ").append(signal.action).append("\n")
                    .append("Risk score: ").append(String.format("%.2f", signal.riskScore));
            updateStatus(builder.toString());
        });

        autoButton.setOnClickListener(v -> {
            PaperTradingEngine paperTradingEngine = new PaperTradingEngine(1000.0);
            String result = paperTradingEngine.runCycle();
            String symbol = secureCoinStrategy.pickSafeSymbol(0.72, 0.68, 0.74, 0.65);
            updateStatus(result + "\nSuggested secure coin: " + symbol + "\nPolicy: " + secureCoinStrategy.describeSelectionPolicy() + "\nNote: this is a paper-trading loop and does not use real funds.");
        });
    }

    private void updateStatus(String text) {
        statusView.setText(text);
    }
}
