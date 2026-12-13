package university.model;

import java.util.Objects;

/** Everyone in the system IS-A Person. */
public abstract class Person {
    private final String id;
    private final String fullName;

    protected Person(String id, String fullName) {
        this.id = Objects.requireNonNull(id, "id");
        this.fullName = Objects.requireNonNull(fullName, "fullName");
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }

    /** Each type prints its own [REG] line. */
    public abstract void registerToSystem();

    /** e.g. "UNDERGRAD", "GRAD", "TA" */
    protected abstract String getTypeTag();

    /** The text inside ( ), e.g. "BS Information Technology" */
    protected abstract String getListingDetail();

    /** The line menu option 1 prints. Same format for everyone. */
    public final String toListingLine() {
        return "[" + getTypeTag() + "] " + id + " - " + fullName + " (" + getListingDetail() + ")";
    }
}