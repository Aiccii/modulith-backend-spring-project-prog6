package be.kdg.backend.restaurant.domain.restaurant;

import java.math.BigDecimal;


public class PriceRangeCriteria {

    private final BigDecimal cheapMaxPrice;      // Default: 10.00
    private final BigDecimal regularMaxPrice;    // Default: 30.00
    private final BigDecimal expensiveMaxPrice;  // Default: 60.00
    // Premium is anything above expensiveMaxPrice

    public static final PriceRangeCriteria DEFAULT = new PriceRangeCriteria(
            new BigDecimal("10.00"),
            new BigDecimal("30.00"),
            new BigDecimal("60.00")
    );

    public PriceRangeCriteria(BigDecimal cheapMaxPrice, BigDecimal regularMaxPrice, BigDecimal expensiveMaxPrice) {
        if (cheapMaxPrice.compareTo(regularMaxPrice) >= 0 ||
                regularMaxPrice.compareTo(expensiveMaxPrice) >= 0) {
            throw new IllegalArgumentException("Price thresholds must be in ascending order");
        }

        this.cheapMaxPrice = cheapMaxPrice;
        this.regularMaxPrice = regularMaxPrice;
        this.expensiveMaxPrice = expensiveMaxPrice;
    }


    public PriceRange determinePriceRange(BigDecimal averageDishPrice) {
        if (averageDishPrice.compareTo(cheapMaxPrice) <= 0) {
            return PriceRange.CHEAP;
        } else if (averageDishPrice.compareTo(regularMaxPrice) <= 0) {
            return PriceRange.REGULAR;
        } else if (averageDishPrice.compareTo(expensiveMaxPrice) <= 0) {
            return PriceRange.EXPENSIVE;
        } else {
            return PriceRange.PREMIUM;
        }
    }

    public BigDecimal getCheapMaxPrice() {
        return cheapMaxPrice;
    }

    public BigDecimal getRegularMaxPrice() {
        return regularMaxPrice;
    }

    public BigDecimal getExpensiveMaxPrice() {
        return expensiveMaxPrice;
    }

    @Override
    public String toString() {
        return String.format("PriceRangeCriteria{CHEAP: ≤%s, REGULAR: ≤%s, EXPENSIVE: ≤%s, PREMIUM: >%s}",
                cheapMaxPrice, regularMaxPrice, expensiveMaxPrice, expensiveMaxPrice);
    }
}
