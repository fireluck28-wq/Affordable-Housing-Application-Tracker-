package housing.model;

/**
 * Represents a person applying for an affordable housing scheme.
 */
public class Applicant {
    private String name;
    private double monthlyIncome;
    private int householdSize;
    private boolean ownsProperty;

    /**
     * Creates an applicant with the given details.
     *
     * @param name          the applicant's full name
     * @param monthlyIncome the applicant's monthly income
     * @param householdSize the number of people in the household (must be at least 1)
     * @param ownsProperty  whether the applicant already owns property
     */
    public Applicant(String name, double monthlyIncome, int householdSize, boolean ownsProperty) {
        setName(name);
        setMonthlyIncome(monthlyIncome);
        setHouseholdSize(householdSize);
        this.ownsProperty = ownsProperty;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        this.name = name;
    }

    public double getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(double monthlyIncome) {
        if (monthlyIncome < 0) {
            throw new IllegalArgumentException("Monthly income must not be negative");
        }
        this.monthlyIncome = monthlyIncome;
    }

    public int getHouseholdSize() {
        return householdSize;
    }

    public void setHouseholdSize(int householdSize) {
        if (householdSize < 1) {
            throw new IllegalArgumentException("Household size must be at least 1");
        }
        this.householdSize = householdSize;
    }

    public boolean ownsProperty() {
        return ownsProperty;
    }

    public void setOwnsProperty(boolean ownsProperty) {
        this.ownsProperty = ownsProperty;
    }
}