package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum TransactionType {
    FREE_TRADE_ZONE(1, "Free Trade Zone", "Supply of goods or services in Free trade zone"),
    DEEMED_SUPPLY(2, "Deemed Supply", "Supply of goods or services without consideration"),
    PROFIT_MARGIN_SCHEME(3, "Profit Margin Scheme", "Supply of goods under the profit margin scheme"),
    SUMMARY_INVOICE(4, "Summary Invoice", "Taxable person makes more than one supply of Goods or Services to the same person in the same calendar month"),
    CONTINUOUS_SUPPLY(5, "Continuous Supply", "Supply of goods and/or services made on recurrent basis"),
    AGENT_BILLING(6, "Agent Billing", "Agent who is a registrant makes a supply on behalf of the principal"),
    E_COMMERCE(7, "Supply Through E-commerce", "Supply of goods or services via E-commerce"),
    EXPORTS(8, "Exports", "Supply of goods or services outside the country");

    private final int position;
    private final String name;
    private final String description;

    private static final Map<Integer, TransactionType> LOOKUP_MAP;

    static {
        Map<Integer, TransactionType> map = new HashMap<>();
        for (TransactionType type : values()) {
            map.put(type.position, type);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    TransactionType(int position, String name, String description) {
        this.position = position;
        this.name = name;
        this.description = description;
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
    public String getDescription() { return description; }

    /**
     * Finds the transaction type by its position (1-8).
     * @param position The integer position code.
     * @return The matching TransactionType or null if not found.
     */
    public static TransactionType fromPosition(int position) {
        return LOOKUP_MAP.get(position);
    }
}