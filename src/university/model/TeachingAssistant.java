package university.model;

import java.util.Objects;
import university.capability.SpecialUpdatable;


/** A teaching assistant: studies like a grad student, but the monthly stipend is deducted from tuition. */
public class TeachingAssistant extends Student implements SpecialUpdatable {
    private static final double RATE_PER_UNIT = 2800.0;
    private static final double LAB_AND_LIBRARY_FEE = 6000.0;

    private final String assignedCourse;
    private double monthlyStipend = 18000.0;   // not final: grants and option 7 change it

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = Objects.requireNonNull(assignedCourse, "assignedCourse");
    }

    public String getAssignedCourse() { return assignedCourse; }
    public double getMonthlyStipend() { return monthlyStipend; }

    /** Used by menu option 7. Refuses a negative stipend. */
    public void setMonthlyStipend(double monthlyStipend) {
        if (monthlyStipend < 0) {
            throw new IllegalArgumentException("Stipend cannot be negative.");
        }
        this.monthlyStipend = monthlyStipend;
    }
    @Override
    public String getSpecialOption() { return "3"; }

    @Override
    public String getSpecialPrompt() { return "New Monthly Stipend: "; }

    @Override
    public void applySpecialUpdate(String input) {
        setMonthlyStipend(Double.parseDouble(input));
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getFullName() + " assigned to assist " + assignedCourse);
    }

    @Override
    protected String getTypeTag() { return "TA"; }

    @Override
    protected String getListingDetail() { return "Assisting: " + assignedCourse; }

    @Override
    public void enrollCourse(String courseCode, int units) {
        addCourse(courseCode, units);
        System.out.println("[ENROLL] TA " + getFullName() + " enrolled in " + courseCode);
    }

    @Override
    public void dropCourse(String courseCode) {
        removeAllCourses(courseCode); // same as legacy: units are not reduced (fixed later in the bugs thread)
        System.out.println("[DROP] TA dropped " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        double grossTuition = (getTotalUnits() * RATE_PER_UNIT) + LAB_AND_LIBRARY_FEE;
        setBalance(grossTuition - monthlyStipend);
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("[BILLING] TA Ledger adjusted by PHP " + amount + ". Net Balance: PHP " + getBalance());
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage > 1) {
            System.out.println("[ERROR] Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
            return;
        }
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + getFullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getCourses() + " | Net Ledger: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0) {
            setCleared(true);
            System.out.println("[CLEARANCE] TA " + getFullName() + " cleared.");
        } else {
            System.out.println("[CLEARANCE] HOLD: TA owes PHP " + getBalance());
        }
    }
}