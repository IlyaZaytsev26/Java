package utils;

import enums.DataTypeEnum;

import java.util.Scanner;

public class Checker {
    public static Object checks_Input(DataTypeEnum type, boolean is_it, String choose) throws NumberFormatException {
        if (!is_it) {
            Scanner sc = new Scanner(System.in);
            choose = sc.nextLine();
        }

        switch (type) {
            case INTEGER:
                return Integer.parseInt(choose);
            case DOUBLE:
                return Double.parseDouble(choose);
            case STRING:
                return choose;
            default:
                throw new NumberFormatException("Unsupported type: " + type);
        }
    }
}
