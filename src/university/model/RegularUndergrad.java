package university.model;

import java.util.Objects;


public class RegularUndergrad extends Student {
    private static final int MAX_UNITS = 24; // one shared copy for the whole class, and final means it never changes.
    private static final double RATE_PER_UNIT = 1500.0;
    private static final double MISC_FEE = 4500.0;

    private final String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = Objects.requireNonNull(program, "program");
    }
}

public String getProgram() {
        return program;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getFullName() + " (" + getId() + ") registered under " + program);
    }
    
    @Override
    protected String getTypeTag() {
        return "UNDERGRAD";
    }

    @Override
    protected String getListingDetail() {
        return program;
    }

    
    