package ai.marmin.constants;


import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum CreditNoteReason {
    SUPPLY_CANCELLED("DL8.61.1.A", "If the supply was cancelled."),
    TAX_TREATMENT_CHANGE("DL8.61.1.B", "If the tax treatment of the supply has changed due to a change in the nature of the supply."),
    CONSIDERATION_ALTERED("DL8.61.1.C", "If the previously agreed consideration for the supply was altered for any reason (i.e. bad debt relief)."),
    GOODS_SERVICES_RETURNED("DL8.61.1.D", "If the recipient of goods or recipient of services returned them to the registrant in full or in part and the Consideration was returned in full or in part."),
    TAX_CHARGED_IN_ERROR("DL8.61.1.E", "If the tax was charged or tax treatment was applied in error."),
    VOLUME_DISCOUNT("VD", "Volume Discount");

    private final String code;
    private final String reason;

    private static final Map<String, CreditNoteReason> LOOKUP_MAP;

    static {
        Map<String, CreditNoteReason> map = new HashMap<>();
        for (CreditNoteReason r : values()) {
            map.put(r.code, r);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    CreditNoteReason(String code, String reason) {
        this.code = code;
        this.reason = reason;
    }

    public String getCode() { return code; }
    public String getReason() { return reason; }

    /**
     * Retrieves the Enum constant based on the compliance code.
     * @param code The string code (e.g., "DL8.61.1.A")
     * @return The matching CreditNoteReason or null if not found.
     */
    public static CreditNoteReason fromCode(String code) {
        if (code == null) return null;
        return LOOKUP_MAP.get(code.trim());
    }
}