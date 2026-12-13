package university.capability;

/** Anything that can be charged, can pay, and can get a discount or grant. */
public interface Billable {
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double amount);
    /** The question menu option 4 shows before asking for the grant value. */
    default String getGrantPrompt() {
        return "Enter discount rate (e.g., 0.20 for 20%): ";
    }
}