package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum PeppolDocumentType {
    BIS_BILLING_INVOICE("158", "PEPPOL BIS Billing v 3 Invoice UBL"),
    BIS_BILLING_CREDIT_NOTE("160", "PEPPOL BIS Billing v 3 CreditNote UBL"),
    INVOICE_RESPONSE("173", "PEPPOL Invoice Response 3.0"),
    PINT_INVOICE_WILDCARD("257", "Peppol PINT Invoice v1.0* (wildcard)"),
    PINT_CREDIT_NOTE_WILDCARD("261", "Peppol PINT CreditNote v1.0* (wildcard)"),
    SG_BIS_BILLING_INVOICE("168", "SG PEPPOL BIS Billing 3.0 Invoice"),
    SG_BIS_BILLING_CREDIT_NOTE("169", "SG PEPPOL BIS Billing 3.0 Credit Note"),
    SG_PINT_INVOICE_WILDCARD("268", "SG PINT Invoice v1.0* (wildcard)"),
    SG_PINT_CREDIT_NOTE_WILDCARD("269", "SG PINT CreditNote v1.0* (wildcard)"),
    SG_PINT_INVOICE_V1("305", "SG PINT Invoice v1.0"),
    SG_PINT_CREDIT_NOTE_V1("306", "SG PINT CreditNote v1.0"),
    ORDER("178", "PEPPOL Order 3.0"),
    ORDER_ONLY("179", "PEPPOL Order Only 3.0"),
    ORDER_RESPONSE("180", "PEPPOL Order Response 3.0"),
    ORDER_AGREEMENT("181", "PEPPOL Order Agreement 3.0"),
    ORDER_CHANGE("240", "Peppol Order Change"),
    ORDER_CANCELLATION("241", "Peppol Order Cancellation"),
    ORDER_RESPONSE_ADVANCED("242", "Peppol Order Response Advanced"),
    ADVANCED_ORDERING_3("243", "Peppol BIS Advanced Ordering 3.0");

    private final String code;
    private final String description;

    private static final Map<String, PeppolDocumentType> LOOKUP_MAP;

    static {
        Map<String, PeppolDocumentType> map = new HashMap<>();
        for (PeppolDocumentType docType : values()) {
            map.put(docType.code, docType);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    PeppolDocumentType(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }

    /**
     * Retrieves the Enum constant based on the numeric Peppol code.
     * @param code The numeric string (e.g., "158")
     * @return The corresponding PeppolDocumentType or null if not found.
     */
    public static PeppolDocumentType fromCode(String code) {
        return LOOKUP_MAP.get(code);
    }

}