package model;

/**
 * Valid manager types in the department store.
 * Lower rank number = more senior (used to build the hierarchy tree).
 */
public enum ManagerType {
    SENIOR_MANAGER("Senior Manager", 1),
    DEPARTMENT_MANAGER("Department Manager", 2),
    TEAM_LEAD("Team Lead", 3),
    SUPERVISOR("Supervisor", 4),
    SALES_ASSOCIATE("Sales Associate", 5);

    private final String label;
    private final int rank;

    ManagerType(String label, int rank) {
        this.label = label;
        this.rank = rank;
    }

    public String getLabel() {
        return label;
    }

    public int getRank() {
        return rank;
    }

    /** Finds a manager type by its label (case-insensitive). Returns null if it does not exist. */
    public static ManagerType fromLabel(String text) {
        if (text == null) {
            return null;
        }
        for (ManagerType type : values()) {
            if (type.label.equalsIgnoreCase(text.trim())) {
                return type;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return label;
    }
}
