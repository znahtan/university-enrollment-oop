package university.model;

import java.util.Objects;

/** A regular undergraduate: max 24 units, PHP 1,500 per unit, discount given as a rate. */
public class RegularUndergrad extends Student {
    private static final int MAX_UNITS = 24;
    private static final double RATE_PER_UNIT = 1500.0;
    private static final double MISC_FEE = 4500.0;

    private final String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = Objects.requireNonNull(program, "program");
    }

    public String getProgram() { return program; }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }

    @Override
    protected String getTypeTag() { return "UNDERGRAD"; }

    @Override
    protected String getListingDetail() { return program; }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (getTotalUnits() + units > MAX_UNITS) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + getFullName());
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Added " + courseCode + " to " + getFullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeFirstCourse(courseCode)) {
            subtractUnits(3); // same as legacy: always subtracts 3 (fixed later in the bugs thread)
            System.out.println("[DROP] Dropped " + courseCode + " for " + getFullName());
        } else {
            System.out.println("[WARN] Course not found.");
        }
    }

    @Override
    public double calculateTuitionOrStipend() {
        double gross = (getTotalUnits() * RATE_PER_UNIT) + MISC_FEE;
        setBalance(gross - (gross * discountRate));
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + getBalance());
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage > 1) {
            System.out.println("[ERROR] Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
            return;
        }
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getFullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0) {
            setCleared(true);
            System.out.println("[CLEARANCE] " + getFullName() + " is CLEARED for exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: " + getFullName() + " still owes PHP " + getBalance());
        }
    }
}