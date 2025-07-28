package enums;

public enum CategoryEnum {
    LENGTH("length"),
    TEMPERATURE("temperature"),
    WEIGHT("weight");

    private final String value;

    CategoryEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
