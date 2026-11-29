package housing;

/**
 * Entry point that demonstrates the tracker workflow.
 */
public class Main {
    public static void main(String[] args) {
        HousingScheme ppr = new HousingScheme("PPR Kuala Lumpur", 3000, 6);
        Applicant ali = new Applicant("Ali", 2000, 4, false);

        EligibilityService eligibility = new EligibilityService(new PPREligibilityRule());
        boolean eligible = eligibility.checkEligibility(ali, ppr);

        HousingApplication application = new HousingApplication(ali, ppr);
        ApplicationNotificationService notifier = new ApplicationNotificationService();
        application.addObserver(notifier);

        ApplicationService service = new ApplicationService(new ApplicationRepository());
        String id = service.submitApplication(application);

        Administrator admin = new Administrator("Cikgu Siti");
        admin.reviewApplication(application, "APPROVED");

        System.out.println(id + " eligible=" + eligible
                + " status=" + application.getStatus()
                + " notifications=" + notifier.getNotifications());
    }
}
