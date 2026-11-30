package housing.controller;

import housing.model.Applicant;
import housing.service.EligibilityService;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.strategy.PPREligibilityRule;

public class ApplicationController {

    public HousingApplication evaluateApplication(
            String name,
            double income,
            int householdSize,
            boolean ownsProperty) {

        Applicant applicant =
                new Applicant(
                        name,
                        income,
                        householdSize,
                        ownsProperty
                );

        HousingScheme scheme =
                new HousingScheme(
                        "PPR Kuala Lumpur",
                        3000,
                        6
                );

        EligibilityService eligibilityService =
                new EligibilityService(
                        new PPREligibilityRule()
                );

        boolean eligible =
                eligibilityService.checkEligibility(
                        applicant,
                        scheme
                );

        HousingApplication application =
                new HousingApplication(
                        applicant,
                        scheme
                );

        if (eligible) {
            application.updateStatus("APPROVED");
        } else {
            application.updateStatus("REJECTED");
        }

        return application;
    }

}
