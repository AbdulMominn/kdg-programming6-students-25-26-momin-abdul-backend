package be.kdg.prog6.project.pricemanagement.domain.valueobjects;

public enum PriceCategory {
    CHEAP("€", "< €10", "Fast food, bakery dishes"),
    REGULAR("€€", "€11 - €30", "Comfort food"),
    EXPENSIVE("€€€", "€31 - €60", "Fine dining, fish menus"),
    PREMIUM("€€€€", "> €60", "Michelin star level dishes");



    private final String symbol;
    private final String range;
    private final String description;

    // Constructor
    PriceCategory(String symbol, String range, String description) {
        this.symbol = symbol;
        this.range = range;
        this.description = description;
    }

    // Getters
    public String getSymbol() { return symbol; }
    public String getRange() { return range; }
    public String getDescription() { return description; }
}
