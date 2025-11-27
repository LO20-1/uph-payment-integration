package valid.uph.webapp.enume;

public enum ValidRoles {
    USER("USER"),
    ADMIN("ADMIN");

    private final String value;

    ValidRoles(String value) {
        this.value = value;
    }

    public static boolean isValid(String role) {
        for (ValidRoles validRole : values()) {
            if (validRole.value.equalsIgnoreCase(role)) {
                return true;
            }
        }
        return false;
    }

    public String getValue() {
        return value;
    }
}