package housing.service;

import housing.strategy.EligibilityRule;
import housing.model.Applicant;
import housing.model.HousingScheme;

/**
 * Service that delegates eligibility checks to a swappable strategy.
 */
public class EligibilityService {
    private EligibilityRule rule;

    /**
     * Creates the service with an initial strategy.
     *
     * @param rule the eligibility strategy to use
     */
    public EligibilityService(EligibilityRule rule) {
        setRule(rule);
    }

    /**
     * Swaps the eligibility strategy at runtime.
     *
     * @param rule the new strategy
     */
    public void setRule(EligibilityRule rule) {
        if (rule == null) {
            throw new IllegalArgumentException("Rule must not be null");
        }
        this.rule = rule;
    }

    /**
     * Checks eligibility using the current strategy.
     *
     * @param applicant the applicant to check
     * @param scheme    the scheme being applied for
     * @return true if the applicant is eligible
     */
    public boolean checkEligibility(Applicant applicant, HousingScheme scheme) {
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant must not be null");
        }
        return rule.isEligible(applicant, scheme);
    }
}