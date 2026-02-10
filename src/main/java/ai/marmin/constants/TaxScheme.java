package ai.marmin.constants;

public enum TaxScheme {
    VAT("VAT", "Value Added Tax");

    private final String code;
    private final String description;

    TaxScheme(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * Look up a TaxScheme by its code.
     */
    public static TaxScheme fromCode(String code) {
        if (code == null) return null;
        for (TaxScheme scheme : TaxScheme.values()) {
            if (scheme.code.equalsIgnoreCase(code)) {
                return scheme;
            }
        }
        throw new IllegalArgumentException("Unknown Tax Scheme: " + code);
    }
}