package com.maziwa.mrefu;

import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class PortfolioTest {
    @Test
    public void portfolioShouldTrackProfitAndRisk() {
        Portfolio portfolio = new Portfolio();
        portfolio.addPosition("BTCUSDT", 0.01, 60000.0);
        portfolio.addPosition("ETHUSDT", 0.02, 3500.0);
        portfolio.updateMarketPrice("BTCUSDT", 62000.0);
        portfolio.updateMarketPrice("ETHUSDT", 3600.0);

        assertTrue(portfolio.getTotalValue() > 0.0);
        assertTrue(portfolio.getRiskScore() >= 0.0);
    }
}
