package housing.strategy;

import housing.model.Applicant;
import housing.model.HousingScheme;

/**
 * Eligibility strategy for RMR schemes: household size based.
 */
public class RMREligibilityRule implements EligibilityRule {

    @Override
    public boolean isEligible(Applicant applicant, HousingScheme scheme) {
        if (applicant == null || scheme == null) {
            throw new IllegalArgumentException("Applicant and scheme must not be null");
        }
        return applicant.getHouseholdSize() <= scheme.getMaxHouseholdSize();
    }
}