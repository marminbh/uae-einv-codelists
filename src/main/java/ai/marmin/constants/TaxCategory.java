package ai.marmin.constants;

public enum TaxCategory {
    STANDARD("S", 5.0, "Standard rate"),
    EXEMPT("E", 0.0, "Exempt from tax"),
    ZERO_RATED("Z", 0.0, "Zero rated"),
    OUT_OF_SCOPE("O", 0.0, "Not subject to tax"),
    REVERSE_CHARGE("AE", 0.0, "VAT Reverse Charge"),
    ADDITIONAL("N", 0.0, "Standard rate additional VAT");

    private final String code;
    private final double rate;
    private final String description;

    TaxCategory(String code, double rate, String description) {
        this.code = code;
        this.rate = rate;
        this.description = description;
    }

    public String getCode() { return code; }
    public double getRate() { return rate; }
    public String getDescription() { return description; }


    public static TaxCategory fromCode(String code) {
        for (TaxCategory category : TaxCategory.values()) {
            if (category.code.equalsIgnoreCase(code)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Unknown TaxCategory code: " + code);
    }
}