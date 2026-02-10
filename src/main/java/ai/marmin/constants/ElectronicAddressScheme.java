package ai.marmin.constants;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public enum ElectronicAddressScheme {
    SIRENE("0002", "System Information et Repertoire des Entreprise et des Etablissements: SIRENE"),
    SWEDISH_ORG_NR("0007", "Organisationsnummer (Swedish legal entities)"),
    SIRET("0009", "SIRET-CODE"),
    LY_TUNNUS("0037", "LY-tunnus"),
    DUNS("0060", "Data Universal Numbering System (D-U-N-S Number)"),
    EAN("0088", "EAN Location Code"),
    DANISH_P_NUMBER("0096", "The Danish Business Authority - P-number (DK:P)"),
    FTI_EDIFORUM_ITALIA("0097", "FTI - Ediforum Italia, (EDIRA compliant)"),
    KVK_NETHERLANDS("0106", "Association of Chambers of Commerce and Industry in the Netherlands (EDIRA compliant)"),
    EUROPEAN_COMMISSION_DIRECTORATES("0130", "Directorates of the European Commission"),
    SIA_OBJECT_ID("0135", "SIA Object Identifiers"),
    SECETI_OBJECT_ID("0142", "SECETI Object Identifiers"),
    AUSTRALIAN_ABN("0151", "Australian Business Number (ABN) Scheme"),
    ICO_CZECH("0154", "Identification number of economic subjects (ICO)"),
    ICO_SLOVAK("0158", "Identification number of economic subject (ICO) Act on State Statistics"),
    ODETTE("0177", "Odette International Limited"),
    SWISS_UIDB("0183", "Swiss Unique Business Identification Number (UIDB)"),
    DIGSTORG("0184", "DIGSTORG"),
    JAPANESE_CORPORATE_NUMBER("0188", "Corporate Number of The Social Security and Tax Number System"),
    DUTCH_ORIGINATOR_ID("0190", "Dutch Originator's Identification Number"),
    ESTONIAN_MINISTRY_JUSTICE("0191", "Centre of Registers and Information Systems of the Ministry of Justice"),
    NORWEGIAN_ORG_NR("0192", "Enhetsregisteret ved Bronnoysundregisterne"),
    UBL_BE_ID("0193", "UBL.BE party identifier"),
    SINGAPORE_UEN("0195", "Singapore UEN identifier"),
    ICELAND_KENNITALA("0196", "Kennitala - Iceland legal id"),
    ERSTORG("0198", "ERSTORG"),
    LEI("0199", "Legal Entity Identifier (LEI)"),
    LITHUANIA_LE_CODE("0200", "Legal entity code (Lithuania)"),
    ITALY_IPA("0201", "Codice Univoco Unità Organizzativa iPA"),
    ITALY_PEC("0202", "Indirizzo di Posta Elettronica Certificata"),
    LEITWEG_ID("0204", "Leitweg-ID"),
    BELGIUM_ENTERPRISE_NR("0208", "Numero d'entreprise / ondernemingsnummer / Unternehmensnummer"),
    GS1("0209", "GS1 identification keys"),
    ITALY_CODICE_FISCALE("0210", "CODICE FISCALE"),
    ITALY_PARTITA_IVA("0211", "PARTITA IVA"),
    FINNISH_ORG_ID("0212", "Finnish Organization Identifier"),
    FINNISH_VAT_ID("0213", "Finnish Organization Value Add Tax Identifier"),
    NET_SERVICE_ID("0215", "Net service ID"),
    OVT_CODE("0216", "OVTcode"),
    LATVIA_UNIFIED_REG_NR("0218", "Unified registration number (Latvia)"),
    JAPAN_QUALIFIED_INVOICE_ISSUER("0221", "The registered number of the qualified invoice issuer (Japan)"),
    MALAYSIA_E_INVOICING("0230", "National e-Invoicing Framework (Malaysia)"),
    UAE_TIN("0235", "UAE Tax Identification Number (TIN)"),
    REGISTER_OF_LEGAL_PERSONS("0240", "Register of legal persons (Répertoire des personnes morales)"),
    GERMANY_VAT("9930", "Germany VAT number"),
    ESTONIA_VAT("9931", "Estonia VAT number"),
    UK_VAT("9932", "United Kingdom VAT number"),
    GREECE_VAT("9933", "Greece VAT number"),
    CROATIA_VAT("9934", "Croatia VAT number"),
    IRELAND_VAT("9935", "Ireland VAT number"),
    LIECHTENSTEIN_VAT("9936", "Liechtenstein VAT number"),
    LITHUANIA_VAT("9937", "Lithuania VAT number"),
    LUXEMBURG_VAT("9938", "Luxemburg VAT number"),
    LATVIA_VAT("9939", "Latvia VAT number"),
    MONACO_VAT("9940", "Monaco VAT number"),
    MONTENEGRO_VAT("9941", "Montenegro VAT number"),
    MACEDONIA_VAT("9942", "Macedonia VAT number"),
    MALTA_VAT("9943", "Malta VAT number"),
    NETHERLANDS_VAT("9944", "Netherlands VAT number"),
    POLAND_VAT("9945", "Poland VAT number"),
    PORTUGAL_VAT("9946", "Portugal VAT number"),
    ROMANIA_VAT("9947", "Romania VAT number"),
    SERBIA_VAT("9948", "Serbia VAT number"),
    SLOVENIA_VAT("9949", "Slovenia VAT number"),
    SLOVAKIA_VAT("9950", "Slovakia VAT number"),
    SAN_MARINO_VAT("9951", "San Marino VAT number"),
    TURKEY_VAT("9952", "Turkey VAT number"),
    VATICAN_VAT("9953", "Holy See (Vatican City State) VAT number"),
    FRENCH_VAT("9957", "French VAT number"),
    USA_EIN("9959", "Employer Identification Number (EIN, USA)"),
    HUNGARY_VAT("9910", "Hungary VAT number"),
    BUSINESS_REGISTERS_NETWORK("9913", "Business Registers Network"),
    AUSTRIA_VAT("9914", "Österreichische Umsatzsteuer-Identifikationsnummer"),
    AUSTRIA_ORG_ID("9915", "Österreichisches Verwaltungs bzw. Organisationskennzeichen"),
    SWIFT("9918", "SOCIETY FOR WORLDWIDE INTERBANK FINANCIAL, TELECOMMUNICATION S.W.I.F.T"),
    GERMAN_BUSINESS_REG_ID("9919", "Kennziffer des Unternehmensregisters"),
    SPAIN_TAX_AGENCY("9920", "Agencia Española de Administración Tributaria"),
    ANDORRA_VAT("9922", "Andorra VAT number"),
    ALBANIA_VAT("9923", "Albania VAT number"),
    BOSNIA_HERZEGOVINA_VAT("9924", "Bosnia and Herzegovina VAT number"),
    BELGIUM_VAT("9925", "Belgium VAT number"),
    BULGARIA_VAT("9926", "Bulgaria VAT number"),
    SWITZERLAND_VAT("9927", "Switzerland VAT number"),
    CYPRUS_VAT("9928", "Cyprus VAT number"),
    CZECH_REPUBLIC_VAT("9929", "Czech Republic VAT number");

    private final String code;
    private final String description;

    private static final Map<String, ElectronicAddressScheme> LOOKUP_MAP;

    static {
        Map<String, ElectronicAddressScheme> map = new HashMap<>();
        for (ElectronicAddressScheme scheme : values()) {
            map.put(scheme.code, scheme);
        }
        LOOKUP_MAP = Collections.unmodifiableMap(map);
    }

    ElectronicAddressScheme(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() { return code; }
    public String getDescription() { return description; }

    /**
     * Finds the Scheme by its 4-digit code.
     */
    public static ElectronicAddressScheme fromCode(String code) {
        return LOOKUP_MAP.get(code);
    }
}