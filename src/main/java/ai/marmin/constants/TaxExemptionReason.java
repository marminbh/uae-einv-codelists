package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum TaxExemptionReason {
    FINANCIAL_SERVICES("DL8.46.1", "Certain financial services"),
    RESIDENTIAL_UNITS("DL8.46.2", "Supply of residential units (lease or sale)"),
    BARE_LAND("DL8.46.3", "Bare land"),
    LOCAL_PASSENGER_TRANSPORT("DL8.46.4", "Local passenger transport");

    private final String code;
    private final String reason;

    // High-performance lookup map
    private static final Map<String, TaxExemptionReason> LOOKUP_MAP;

    static {
        Map<String, TaxExemptionReason> map = new HashMap<>();
        for (TaxExemptionReason item : values()) {
            map.put(item.code, item);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    TaxExemptionReason(String code, String reason) {
        this.code = code;
        this.reason = reason;
    }

    public String getCode() { return code; }
    public String getReason() { return reason; }

    /**
     * Retrieve Enum by its tax authority code (e.g., "DL8.46.1").
     * @param code The alphanumeric code string.
     * @return Matching TaxExemptionReason or null.
     */
    public static TaxExemptionReason fromCode(String code) {
        if (code == null) return null;
        return LOOKUP_MAP.get(code.trim());
    }
}
