package university.model;

import java.util.Objects;
import university.capability.SpecialUpdatable;

/** An international exchange student: flat fees, can only enroll while the visa is ACTIVE. */
public class ExchangeStudent extends Student implements SpecialUpdatable {
    private static final double ADMIN_FEE = 5000.0;
    private static final double FOREIGN_STUDENT_SURCHARGE = 7500.0;

    private final String homeUniversity;
    private String visaStatus;           // not final: option 7 can change it later

    public ExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = Objects.requireNonNull(homeUniversity, "homeUniversity");
        this.visaStatus = Objects.requireNonNull(visaStatus, "visaStatus");
    }

    public String getHomeUniversity() { return homeUniversity; }
    public String getVisaStatus() { return visaStatus; }

    /** Used by menu option 7. Only this method can change the visa status. */
    public void setVisaStatus(String visaStatus) {
        this.visaStatus = Objects.requireNonNull(visaStatus, "visaStatus");
    }
    @Override
    public String getSpecialOption() { return "2"; }

    @Override
    public String getSpecialPrompt() { return "New Visa Status: "; }

    @Override
    public void applySpecialUpdate(String input) {
        setVisaStatus(input);
    }

    /** One place for the visa rule, used by enroll and clearance. */
    private boolean isVisaActive() {
        return visaStatus.equalsIgnoreCase("ACTIVE");
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getFullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    protected String getTypeTag() { return "EXCHANGE"; }

    @Override
    protected String getListingDetail() { return homeUniversity; }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (!isVisaActive()) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Exchange student enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        removeAllCourses(courseCode); // same as legacy: units are not reduced (fixed later in the bugs thread)
        System.out.println("[DROP] Removed " + courseCode + " from exchange record.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        setBalance(ADMIN_FEE + FOREIGN_STUDENT_SURCHARGE);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("[BILLING] Foreign wire/cash payment of PHP " + amount + ". Remaining: PHP " + getBalance());
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage > 1) {
            System.out.println("[ERROR] Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
            return;
        }
        setBalance(getBalance() - (FOREIGN_STUDENT_SURCHARGE * percentage));
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getFullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + getCourses() + " | Due: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0 && isVisaActive()) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }
}