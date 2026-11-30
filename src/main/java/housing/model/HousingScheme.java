package housing.model;

/**
 * Represents an affordable housing scheme with its eligibility limits.
 */
public class HousingScheme {
    private String schemeName;
    private double incomeCeiling;
    private int maxHouseholdSize;

    /**
     * Creates a housing scheme.
     *
     * @param schemeName      the name of the scheme
     * @param incomeCeiling   the maximum monthly income allowed (must not be negative)
     * @param maxHouseholdSize the maximum household size allowed (must be at least 1)
     */
    public HousingScheme(String schemeName, double incomeCeiling, int maxHouseholdSize) {
        if (schemeName == null || schemeName.isBlank()) {
            throw new IllegalArgumentException("Scheme name must not be blank");
        }
        if (incomeCeiling < 0) {
            throw new IllegalArgumentException("Income ceiling must not be negative");
        }
        if (maxHouseholdSize < 1) {
            throw new IllegalArgumentException("Max household size must be at least 1");
        }
        this.schemeName = schemeName;
        this.incomeCeiling = incomeCeiling;
        this.maxHouseholdSize = maxHouseholdSize;
    }

    public String getSchemeName() {
        return schemeName;
    }

    public double getIncomeCeiling() {
        return incomeCeiling;
    }

    public int getMaxHouseholdSize() {
        return maxHouseholdSize;
    }

    /**
     * Returns a human readable description of this scheme.
     *
     * @return the scheme details as a string
     */
    public String getSchemeDetails() {
        return schemeName + " | income ceiling: " + incomeCeiling
                + " | max household: " + maxHouseholdSize;
    }
}
