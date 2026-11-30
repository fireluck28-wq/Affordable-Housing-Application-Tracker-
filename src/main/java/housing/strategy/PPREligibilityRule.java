package housing.strategy;

import housing.model.Applicant;
import housing.model.HousingScheme;

/**
 * Eligibility strategy for PPR schemes: income based, no property ownership.
 */
public class PPREligibilityRule implements EligibilityRule {

    @Override
    public boolean isEligible(Applicant applicant, HousingScheme scheme) {
        if (applicant == null || scheme == null) {
            throw new IllegalArgumentException("Applicant and scheme must not be null");
        }
        return applicant.getMonthlyIncome() <= scheme.getIncomeCeiling()
                && !applicant.ownsProperty();
    }
}
