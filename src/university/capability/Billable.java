package university.capability;

/** Anything that can be charged, can pay, and can get a discount or grant. */
public interface Billable {
    double calculateTuitionOrStipend();
    void processPayment(double amount);
    void applyScholarshipOrGrant(double amount);
}