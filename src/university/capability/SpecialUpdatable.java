package university.capability;

/** Something with one special attribute that menu option 7 can change. */
public interface SpecialUpdatable {

    /** Which option 7 sub-choice this type answers to: "1", "2" or "3". */
    String getSpecialOption();

    /** The question to show, e.g. "New Thesis Topic: " */
    String getSpecialPrompt();

    /** Changes the attribute using what the user typed. */
    void applySpecialUpdate(String input);
}