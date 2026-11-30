package housing.strategy;

import housing.model.Applicant;
import housing.model.HousingScheme;

/**
 * Strategy interface for scheme specific eligibility rules.
 */
public interface EligibilityRule {
    /**
     * Checks whether the given applicant qualifies for the given scheme.
     *
     * @param applicant the applicant to check
     * @param scheme    the scheme being applied for
     * @return true if the applicant is eligible
     */
    boolean isEligible(Applicant applicant, HousingScheme scheme);
}
