package university.model;

import java.util.Objects;
import university.capability.SpecialUpdatable;

/** A graduate student: max 12 units, PHP 2,800 per unit, grant given as a flat amount. */
public class GraduateStudent extends Student implements SpecialUpdatable {
    private static final int MAX_UNITS = 12;
    private static final double RATE_PER_UNIT = 2800.0;
    private static final double LAB_AND_LIBRARY_FEE = 6000.0;

    private String thesisTopic;          // not final: option 7 can change it later
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = Objects.requireNonNull(thesisTopic, "thesisTopic");
    }

    public String getThesisTopic() { return thesisTopic; }

    /** Used by menu option 7. Only this method can change the thesis topic. */
    public void setThesisTopic(String thesisTopic) {
        this.thesisTopic = Objects.requireNonNull(thesisTopic, "thesisTopic");
    }

    @Override
    public String getSpecialOption() { return "1"; }

    @Override
    public String getSpecialPrompt() { return "New Thesis Topic: "; }

    @Override
    public void applySpecialUpdate(String input) {
        setThesisTopic(input);
    }


    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getFullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    @Override
    protected String getTypeTag() { return "GRAD"; }

    @Override
    protected String getListingDetail() { return "Thesis: " + thesisTopic; }

    @Override
    public void enrollCourse(String courseCode, int units) {
        if (getTotalUnits() + units > MAX_UNITS) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + getFullName());
            return;
        }
        addCourse(courseCode, units);
        System.out.println("[ENROLL] Added grad course " + courseCode + " to " + getFullName());
    }

    @Override
    public void dropCourse(String courseCode) {
        if (removeFirstCourse(courseCode)) {
            subtractUnits(3); // same as legacy: always subtracts 3 (fixed later in the bugs thread)
            System.out.println("[DROP] Dropped grad course " + courseCode);
        }
        // legacy prints nothing when the course is not found
    }

    @Override
    public double calculateTuitionOrStipend() {
        double gross = (getTotalUnits() * RATE_PER_UNIT) + LAB_AND_LIBRARY_FEE;
        setBalance(Math.max(0, gross - researchGrant));
        return getBalance();
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("[BILLING] Grad payment of PHP " + amount + " received. Remaining: PHP " + getBalance());
    }

    @Override
    public void applyScholarshipOrGrant(double flatAmount) {
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getFullName());
    }

    @Override
    public String getGrantPrompt() {
        return "Enter flat research grant in PHP: ";
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + getFullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0) {
            setCleared(true);
            System.out.println("[CLEARANCE] Grad student " + getFullName() + " is CLEARED.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Balance remaining PHP " + getBalance());
        }
    }
}