package university.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import university.capability.Billable;
import university.capability.Clearable;
import university.capability.Enrollable;
import university.capability.Recordable;

/** A Person who takes courses for credit, pays tuition and needs clearance. */
public abstract class Student extends Person
        implements Enrollable, Billable, Recordable, Clearable {

    private final List<String> courses = new ArrayList<>();
    private int totalUnits = 0;
    private double balance = 0.0;
    private boolean cleared = false;

    protected Student(String id, String fullName) {
        super(id, fullName);
    }

    // ----- read-only access (anyone can look) -----
    public List<String> getCourses() { return Collections.unmodifiableList(courses); } //you can look at the list but can't add to it from outside.
    public int getTotalUnits() { return totalUnits; }
    public double getBalance() { return balance; }
    public boolean isCleared() { return cleared; }

    // ----- changes (only child classes can do these) -----
    protected void addCourse(String courseCode, int units) {
        courses.add(courseCode + " (" + units + "u)");
        totalUnits += units;
    }

    /** Removes the first matching course. Returns true if one was found. */
    protected boolean removeFirstCourse(String courseCode) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).startsWith(courseCode)) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    /** Removes every matching course. */
    protected void removeAllCourses(String courseCode) {
        courses.removeIf(c -> c.startsWith(courseCode));
    }

    protected void subtractUnits(int units) { totalUnits -= units; }
    protected void setBalance(double balance) { this.balance = balance; }
    protected void setCleared(boolean cleared) { this.cleared = cleared; }
}