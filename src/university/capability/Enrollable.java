package university.capability;

/** Anything that can add and drop courses. */
public interface Enrollable {
    void enrollCourse(String courseCode, int units);
    void dropCourse(String courseCode);
}