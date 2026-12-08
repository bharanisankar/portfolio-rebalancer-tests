Feature: Portfolio rebalancing
  The rebalancer works out how many shares to buy or sell so every security reaches its target percentage.

  Scenario: TC01 - Rebalance a portfolio with underweight, overweight and balanced positions
    Given the total asset is 100000
    And the portfolio holds
      | symbol | target | current | price |
      | IBM    | 20     | 10      | 150   |
      | MSFT   | 20     | 20      | 90    |
      | ORCL   | 20     | 30      | 220   |
      | AAPL   | 20     | 20      | 450   |
      | HD     | 20     | 20      | 70    |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | IBM    | 66.67        | 66     |
      | MSFT   | 0.00         | 0      |
      | ORCL   | -45.45       | -45    |
      | AAPL   | 0.00         | 0      |
      | HD     | 0.00         | 0      |

  Scenario: TC02 - Portfolio already aligned to target weights
    Given the total asset is 100000
    And the portfolio holds
      | symbol | target | current | price |
      | IBM    | 20     | 20      | 150   |
      | MSFT   | 20     | 20      | 90    |
      | ORCL   | 20     | 20      | 220   |
      | AAPL   | 20     | 20      | 450   |
      | HD     | 20     | 20      | 70    |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | IBM    | 0.00         | 0      |
      | MSFT   | 0.00         | 0      |
      | ORCL   | 0.00         | 0      |
      | AAPL   | 0.00         | 0      |
      | HD     | 0.00         | 0      |

  Scenario: TC03 - Exact whole-share division with no remainder
    Given the total asset is 100000
    And the portfolio holds
      | symbol | target | current | price |
      | IBM    | 60     | 50      | 200   |
      | ORCL   | 40     | 50      | 250   |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | IBM    | 50.00        | 50     |
      | ORCL   | -40.00       | -40    |

  Scenario: TC04 - Fractional shares are truncated to whole shares
    Given the total asset is 75000
    And the portfolio holds
      | symbol | target | current | price |
      | MSFT   | 55     | 45      | 90    |
      | HD     | 45     | 55      | 70    |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | MSFT   | 83.33        | 83     |
      | HD     | -107.14      | -107   |

  Scenario: TC05 - Underweight security results in a buy recommendation
    Given the total asset is 100000
    And the portfolio holds
      | symbol | target | current | price |
      | IBM    | 25     | 20      | 50    |
      | HD     | 75     | 80      | 100   |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | IBM    | 100.00       | 100    |
      | HD     | -50.00       | -50    |

  Scenario: TC06 - Overweight security results in a sell recommendation
    Given the total asset is 100000
    And the portfolio holds
      | symbol | target | current | price |
      | AAPL   | 25     | 30      | 50    |
      | MSFT   | 75     | 70      | 100   |
    When the portfolio is rebalanced
    Then the shares to trade are
      | symbol | exact shares | shares |
      | AAPL   | -100.00      | -100   |
      | MSFT   | 50.00        | 50     |
