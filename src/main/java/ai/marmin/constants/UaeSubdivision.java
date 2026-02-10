package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum UaeSubdivision {
    ABU_DHABI("AUH", "Abu Dhabi"),
    DUBAI("DXB", "Dubai"),
    SHARJAH("SHJ", "Sharjah"),
    UMM_AL_QUWAIN("UAQ", "Umm Al Quwain"),
    FUJAIRAH("FUJ", "Fujairah"),
    AJMAN("AJM", "Ajman"),
    RAS_AL_KHAIMAH("RAK", "Ras Al Khaimah");

    private final String code;
    private final String name;

    private static final Map<String, UaeSubdivision> LOOKUP_MAP;

    static {
        Map<String, UaeSubdivision> map = new HashMap<>();
        for (UaeSubdivision emirate : values()) {
            map.put(emirate.code, emirate);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    UaeSubdivision(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public String getCode() { return code; }
    public String getName() { return name; }

    /**
     * Retrieves the Enum constant based on the 3-letter airport/subdivision code.
     * @param code The string code (e.g., "DXB")
     * @return The matching UaeSubdivision or null if not found.
     */
    public static UaeSubdivision fromCode(String code) {
        if (code == null) return null;
        return LOOKUP_MAP.get(code.toUpperCase().trim());
    }
}