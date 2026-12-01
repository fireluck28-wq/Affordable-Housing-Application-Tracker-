package housing.model;

import housing.observer.StatusObserver;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single application submitted by an applicant to a scheme.
 * Acts as the Subject in the Observer pattern.
 */
public class HousingApplication {
    private Applicant applicant;
    private HousingScheme scheme;
    private String status;
    private LocalDate submissionDate;
    private List<StatusObserver> observers = new ArrayList<>();
    private String eligibility;

    /**
     * Creates an application and records today as its submission date.
     *
     * @param applicant the applicant
     * @param scheme    the scheme applied for
     */
    public HousingApplication(Applicant applicant, HousingScheme scheme) {
        if (applicant == null) {
            throw new IllegalArgumentException("Applicant must not be null");
        }
        if (scheme == null) {
            throw new IllegalArgumentException("Scheme must not be null");
        }
        this.applicant = applicant;
        this.scheme = scheme;
        this.status = "PENDING";
        this.submissionDate = LocalDate.now();
    }

    /**
     * Registers an observer to be notified of status changes.
     *
     * @param observer the observer to add
     */
    public void addObserver(StatusObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    /**
     * Updates the status and notifies all registered observers.
     *
     * @param newStatus the new status value
     */
    public void updateStatus(String newStatus) {
        if (newStatus == null || newStatus.isBlank()) {
            throw new IllegalArgumentException("Status must not be blank");
        }
        this.status = newStatus;
        notifyObservers(newStatus);
    }

    public void updateEligibility(String eligible) {
        if (eligible == null || eligible.isBlank()) {
            throw new IllegalArgumentException("Eligible must not be blank");
        }
        this.eligibility = eligible;
    }

    private void notifyObservers(String newStatus) {
        for (StatusObserver observer : observers) {
            observer.onStatusChanged(this, newStatus);
        }
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public HousingScheme getScheme() {
        return scheme;
    }

    public String getStatus() {
        return status;
    }

    public String getEligibility() { return eligibility; }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

}