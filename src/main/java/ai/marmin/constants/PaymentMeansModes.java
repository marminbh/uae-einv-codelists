package ai.marmin.constants;

public enum PaymentMeansModes {
    INSTRUMENT_NOT_DEFINED("1", "Instrument not defined"),
    IN_CASH("10", "In cash"),
    CHEQUE("20", "Cheque"),
    BANKERS_DRAFT("21", "Banker's draft"),
    CREDIT_TRANSFER("30", "Credit transfer"),
    DIRECT_DEBIT("49", "Direct debit"),
    CREDIT_CARD("54", "Credit card"),
    DEBIT_CARD("55", "Debit card"),
    ONLINE_PAYMENT_SERVICE("68", "Online payment service");

    private final String code;
    private final String description;

    PaymentMeansModes(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }

    /**
     * Look up the PaymentMeans by its numeric code.
     */
    public static PaymentMeansModes fromCode(String code) {
        if (code == null) return null;
        for (PaymentMeansModes pm : PaymentMeansModes.values()) {
            if (pm.code.equals(code)) {
                return pm;
            }
        }
        return INSTRUMENT_NOT_DEFINED; // Defaulting to 1 if not recognized
    }
}