package ai.marmin.constants;

public enum RegistrationType {
    PASSPORT("PAS", "Passport", "B2C"),
    COMMERCIAL_TRADE_LICENSE("TL", "Commercial/Trade License", "B2B"),
    CABINET_DECISION("CD", "Cabinet Decision", "B2B"),
    EMIRATES_ID("EID", "Emirates ID", "B2C");

    private final String code;
    private final String description;
    private final String scope;

    RegistrationType(String code, String description, String scope) {
        this.code = code;
        this.description = description;
        this.scope = scope;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }
    public String getScope() { return scope; }


    /**
     * Look up by code (e.g., "EID")
     */
    public static RegistrationType fromCode(String code) {
        for (RegistrationType type : RegistrationType.values()) {
            if (type.code.equalsIgnoreCase(code)) {
                return type;
            }
        }
        return null;
    }
}