package com.bharani.rebalancer.steps;

import com.bharani.rebalancer.Rebalancer;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

public class RebalancerSteps {

    private final Rebalancer rebalancer = new Rebalancer();
    private Map<String, BigDecimal> result;

    @Given("the total asset is {double}")
    public void theTotalAssetIs(double totalAsset) {
        rebalancer.totalAsset = totalAsset;
    }

    @Given("the portfolio holds")
    public void thePortfolioHolds(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        int size = rows.size();

        rebalancer.symbols = new String[size];
        rebalancer.targetPercent = new double[size];
        rebalancer.currentPercent = new double[size];
        rebalancer.unitPrice = new double[size];

        for (int i = 0; i < size; i++) {
            Map<String, String> row = rows.get(i);
            rebalancer.symbols[i] = row.get("symbol");
            rebalancer.targetPercent[i] = numberIn(row, "target");
            rebalancer.currentPercent[i] = numberIn(row, "current");
            rebalancer.unitPrice[i] = numberIn(row, "price");
        }
    }

    @When("the portfolio is rebalanced")
    public void thePortfolioIsRebalanced() {
        result = rebalancer.rebalance();
    }

    @Then("the shares to trade are")
    public void theSharesToTradeAre(DataTable table) {
        for (Map<String, String> expected : table.asMaps()) {
            String symbol = expected.get("symbol");
            int i = Arrays.asList(rebalancer.symbols).indexOf(symbol);

            BigDecimal exactShares = rebalancer.exactShares(i).setScale(2, RoundingMode.HALF_UP);
            BigDecimal wholeShares = result.get(symbol);

            assertThat(exactShares).as("exact shares for " + symbol).isEqualByComparingTo(expected.get("exact shares"));
            assertThat(wholeShares).as("shares for " + symbol).isEqualByComparingTo(expected.get("shares"));
        }
    }

    private double numberIn(Map<String, String> row, String column) {
        return Double.parseDouble(row.get(column));
    }
}
