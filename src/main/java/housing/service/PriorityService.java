package housing.service;

import housing.model.Applicant;
import housing.model.HousingApplication;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Calculates priority scores and ranks applications.
 */
public class PriorityService {
    private static final double INCOME_WEIGHT = 1.0;
    private static final double HOUSEHOLD_WEIGHT = 100.0;
    private static final int MIN_HOUSEHOLD = 1;

    /**
     * Calculates a priority score. Lower income and larger household score higher.
     *
     * @param application the application to score
     * @return the priority score
     */
    public double calculatePriority(HousingApplication application) {
        if (application == null) {
            throw new IllegalArgumentException("Application must not be null");
        }
        Applicant applicant = application.getApplicant();
        double incomePart = INCOME_WEIGHT * applicant.getMonthlyIncome();
        double householdPart = HOUSEHOLD_WEIGHT
                * Math.max(applicant.getHouseholdSize(), MIN_HOUSEHOLD);
        return (incomePart + householdPart) * -1;
    }

    /**
     * Ranks applications from highest to lowest priority.
     *
     * @param applications the applications to rank
     * @return a new list sorted by descending priority
     */
    public List<HousingApplication> rankApplication(List<HousingApplication> applications) {
        if (applications == null) {
            throw new IllegalArgumentException("Application list must not be null");
        }
        List<HousingApplication> ranked = new ArrayList<>(applications);
        ranked.sort(Comparator.comparingDouble(this::calculatePriority).reversed());
        return ranked;
    }
}
