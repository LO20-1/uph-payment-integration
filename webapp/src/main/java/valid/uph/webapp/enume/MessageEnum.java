package valid.uph.webapp.enume;

public enum MessageEnum {
    FAILED_DELETE_NOT_NULL_ROLE("There's still user with this role!");

    private final String value;

    MessageEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}