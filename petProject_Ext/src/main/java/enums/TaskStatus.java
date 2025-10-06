package enums;

public enum TaskStatus {
    TODO("К выполнению"),
    IN_PROGRESS("В работе"),
    DONE("Выполнено");

    private final String value;

    TaskStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
