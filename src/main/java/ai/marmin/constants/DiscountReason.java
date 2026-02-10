package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum DiscountReason {
    BONUS_AHEAD_OF_SCHEDULE("41", "Bonus for works ahead of schedule"),
    OTHER_BONUS("42", "Other bonus"),
    MANUFACTURER_CONSUMER_DISCOUNT("60", "Manufacturer's consumer discount"),
    MILITARY_STATUS("62", "Due to military status"),
    WORK_ACCIDENT("63", "Due to work accident"),
    SPECIAL_AGREEMENT("64", "Special agreement"),
    PRODUCTION_ERROR("65", "Production error discount"),
    NEW_OUTLET("66", "New outlet discount"),
    SAMPLE_DISCOUNT("67", "Sample discount"),
    END_OF_RANGE("68", "End-of-range discount"),
    INCOTERM_DISCOUNT("70", "Incoterm discount"),
    POS_THRESHOLD_ALLOWANCE("71", "Point of sales threshold allowance"),
    MATERIAL_SURCHARGE_DEDUCTION("88", "Material surcharge/deduction"),
    GENERAL_DISCOUNT("95", "Discount"),
    SPECIAL_REBATE("100", "Special rebate"),
    FIXED_LONG_TERM("102", "Fixed long term"),
    TEMPORARY_DISCOUNT("103", "Temporary"),
    STANDARD_DISCOUNT("104", "Standard"),
    YEARLY_TURNOVER("105", "Yearly turnover");

    private final String code;
    private final String description;

    private static final Map<String, DiscountReason> LOOKUP_MAP;

    static {
        Map<String, DiscountReason> map = new HashMap<>();
        for (DiscountReason reason : values()) {
            map.put(reason.code, reason);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    DiscountReason(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }

    /**
     * Retrieves the DiscountReason based on the UN/EDIFACT code.
     * @param code The numeric string code (e.g., "95")
     * @return The matching DiscountReason or null if not found.
     */
    public static DiscountReason fromCode(String code) {
        if (code == null) return null;
        return LOOKUP_MAP.get(code.trim());
    }
}