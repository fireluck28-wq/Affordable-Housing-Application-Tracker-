package housing.controller;

import housing.model.Applicant;
import housing.repository.ApplicationRepository;
import housing.service.ApplicationService;
import housing.service.EligibilityService;
import housing.model.HousingApplication;
import housing.model.HousingScheme;
import housing.strategy.PPREligibilityRule;
import housing.strategy.RMPREligibilityRule;
import housing.service.PriorityService;

import java.util.List;

public class ApplicationController {

    private ApplicationService applicationService;
    private ApplicationRepository repository;

    private String latestApplicationId;

    private PriorityService priorityService;
    private double latestPriorityScore;

    public ApplicationController() {

        repository =
                new ApplicationRepository();

        applicationService =
                new ApplicationService(
                        repository
                );

        priorityService =
                new PriorityService();

    }

    public HousingApplication evaluateApplication(
            String name,
            double income,
            int householdSize,
            boolean ownsProperty,
            String selectedScheme) {

        Applicant applicant =
                new Applicant(
                        name,
                        income,
                        householdSize,
                        ownsProperty
                );

        HousingScheme scheme;
        EligibilityService eligibilityService;

        if(selectedScheme.equals("RMPR Klang")) {

            scheme =
                    new HousingScheme(
                            "RMPR Klang",
                            5000,
                            8
                    );

            eligibilityService =
                    new EligibilityService(
                            new RMPREligibilityRule()
                    );

        }
        else {

            scheme =
                    new HousingScheme(
                            "PPR Klang",
                            3000,
                            6
                    );

            eligibilityService =
                    new EligibilityService(
                            new PPREligibilityRule()
                    );
        }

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

        latestApplicationId =
                applicationService.submitApplication(
                        application
                );

        latestPriorityScore =
                priorityService.calculatePriority(
                        application
                );

        if (eligible) {
            application.updateStatus("APPROVED");
        } else {
            application.updateStatus("REJECTED");
        }

        return application;
    }

    public String getLatestApplicationId() {
        return latestApplicationId;
    }

    public double getLatestPriorityScore() {
        return latestPriorityScore;
    }

    public String getApplicantRankings() {

        List<HousingApplication> applications =
                applicationService.getApplications();

        List<HousingApplication> ranked =
                priorityService.rankApplication(
                        applications
                );

        StringBuilder result =
                new StringBuilder(
                        "Applicant Rankings\n\n"
                );

        int rank = 1;

        for(HousingApplication application : ranked) {

            if(!application.getStatus().equals("APPROVED")) {
                continue;
            }

            result.append(rank)
                    .append(". ")
                    .append(
                            application.getApplicant()
                                    .getName()
                    )
                    .append("\n")
                    .append("Score: ")
                    .append(
                            Math.abs(
                                    priorityService
                                            .calculatePriority(
                                                    application
                                            )
                            )
                    )
                    .append("\n\n");

            rank++;
        }

        return result.toString();
    }

}
