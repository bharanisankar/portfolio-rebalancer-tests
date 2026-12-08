package com.bharani.rebalancer;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Map;

public class Rebalancer {

    private static final BigDecimal HUNDRED = BigDecimal.valueOf(100);
    private static final int DECIMAL_PLACES = 10;

    public double totalAsset = 100000;
    public String[] symbols = {"IBM", "MSFT", "ORCL", "AAPL", "HD"};
    public double[] targetPercent = {20, 20, 20, 20, 20};
    public double[] currentPercent = {10, 20, 30, 20, 20};
    public double[] unitPrice = {150, 90, 220, 450, 70};

    public BigDecimal exactShares(int i) {
        BigDecimal total = BigDecimal.valueOf(totalAsset);
        BigDecimal target = BigDecimal.valueOf(targetPercent[i]);
        BigDecimal current = BigDecimal.valueOf(currentPercent[i]);
        BigDecimal price = BigDecimal.valueOf(unitPrice[i]);

        BigDecimal percentToTrade = target.subtract(current);
        BigDecimal dollarsToTrade = total.multiply(percentToTrade).divide(HUNDRED, DECIMAL_PLACES, RoundingMode.HALF_UP);

        return dollarsToTrade.divide(price, DECIMAL_PLACES, RoundingMode.HALF_UP);
    }

    public Map<String, BigDecimal> rebalance() {
        Map<String, BigDecimal> sharesBySymbol = new LinkedHashMap<>();
        for (int i = 0; i < symbols.length; i++) {
            BigDecimal exact = exactShares(i);
            BigDecimal wholeShares = exact.setScale(0, RoundingMode.DOWN);
            sharesBySymbol.put(symbols[i], wholeShares);
        }
        return sharesBySymbol;
    }
}
