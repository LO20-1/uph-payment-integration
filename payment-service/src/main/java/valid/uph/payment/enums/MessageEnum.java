package valid.uph.payment.enums;

public enum MessageEnum {
    STUDENT_ID_NOT_EMPLID("Student_id is not emplid"),

    NO_TRANSACTIONS_FOUND("No Transactions to be found"),

    TRANSACTIONS_SUCCESS("Transactions success"),

    TRANSACTIONS_FAILED("Transactions failed"),

    TRANSACTIONS_PENDING("Transactions pending"),

    INQUIRY_FAILED("Inquiry failed"),

    INQUIRY_NULL("Inquiry null"),

    PAYMENT_FAILED("Payment failed"),

    PAYMENT_NULL("Payment null"),
    ;

    private final String message;

    MessageEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
