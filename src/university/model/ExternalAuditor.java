package university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import university.capability.Billable;
import university.capability.Clearable;
import university.capability.Enrollable;
import university.capability.Recordable;

/** An outside auditor: IS-A Person but NOT a Student (no credit, no units). Pays PHP 2,000 per audited course. */
public class ExternalAuditor extends Person
        implements Enrollable, Billable, Recordable, Clearable {
    private static final double FEE_PER_COURSE = 2000.0;

    private final String organization;
    private final List<String> auditedCourses = new ArrayList<>();
    private double flatFeeBalance = 0.0;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = Objects.requireNonNull(organization, "organization");
    }

    public String getOrganization() { return organization; }
    public List<String> getAuditedCourses() { return Collections.unmodifiableList(auditedCourses); }
    public double getFlatFeeBalance() { return flatFeeBalance; }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getFullName() + " from " + organization);
    }

    @Override
    protected String getTypeTag() { return "AUDITOR"; }

    @Override
    protected String getListingDetail() { return organization; }

    @Override
    public void enrollCourse(String courseCode, int units) {
        auditedCourses.add(courseCode + " [AUDIT]");   // units ignored: auditors earn no credit
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public void dropCourse(String courseCode) {
        auditedCourses.removeIf(c -> c.startsWith(courseCode));
        System.out.println("[AUDIT] Removed " + courseCode);
    }

    @Override
    public double calculateTuitionOrStipend() {
        flatFeeBalance = auditedCourses.size() * FEE_PER_COURSE;
        return flatFeeBalance;
    }

    @Override
    public void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("[ERROR] Invalid payment amount.");
            return;
        }
        flatFeeBalance -= amount;
        System.out.println("[BILLING] Audit fee paid: PHP " + amount + ". Remaining: PHP " + flatFeeBalance);
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        if (percentage > 1) {
            System.out.println("[ERROR] Rate must be from 0 to 1 (e.g., 0.20 for 20%).");
            return;
        }
        flatFeeBalance -= (flatFeeBalance * percentage);
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getFullName() + " ===");
        System.out.println("Audited Courses: " + auditedCourses);
    }

    @Override
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (flatFeeBalance <= 0 ? "ACTIVE" : "SUSPENDED"));
    }
}