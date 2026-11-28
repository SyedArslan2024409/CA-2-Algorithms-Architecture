package model;

/** Departments that exist in the department store. */
public enum Department {
    CUSTOMER_SERVICE("Customer Service"),
    WOMENSWEAR("Womenswear"),
    MENSWEAR("Menswear"),
    FOOTWEAR("Footwear"),
    COSMETICS("Cosmetics"),
    ELECTRONICS("Electronics"),
    HOME_AND_GARDEN("Home and Garden"),
    HUMAN_RESOURCES("Human Resources"),
    FINANCE("Finance");

    private final String label;

    Department(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** Finds a department by its label (case-insensitive). Returns null if it does not exist. */
    public static Department fromLabel(String text) {
        if (text == null) {
            return null;
        }
        for (Department dept : values()) {
            if (dept.label.equalsIgnoreCase(text.trim())) {
                return dept;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return label;
    }
}
