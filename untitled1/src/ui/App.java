package ui;

import converters.LengthConverter;
import converters.TemperatureConverter;
import converters.WeightConverter;
import enums.*;
import utils.Checker;

import java.util.Scanner;

public class App {
    public static void app() {
        Scanner sc = new Scanner(System.in);
        String input, category = "", from_unit = "", to_unit = "";
        String[] format;
        double value = 0, result;

        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║   Введите данные для конвертации в формате:        ║");
        System.out.println("║   category value from_unit to_unit                 ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.print("👉 ");

        input = sc.nextLine();
        format = input.split(" ");

        if (format.length != 4) {
            System.out.println("\n❗ Неверный формат. Ожидается: category value from_unit to_unit\n");
            app();
        } else {
            try {
                category = (String) Checker.checks_Input(DataTypeEnum.STRING, true, format[0]);
                value = (double) Checker.checks_Input(DataTypeEnum.DOUBLE, true, format[1]);
                from_unit = (String) Checker.checks_Input(DataTypeEnum.STRING, true, format[2]);
                to_unit = (String) Checker.checks_Input(DataTypeEnum.STRING, true, format[3]);
            } catch (NumberFormatException e) {
                System.out.println("\n❗ Неверный формат. Ожидается:");
                System.out.println("➡️ category(String) value(double) from_unit(String) to_unit(String)\n");
            }

            try {
                if (category.equals(CategoryEnum.WEIGHT.getValue())) {
                    WeightConverter converter = new WeightConverter();
                    result = converter.convert(value, WeightEnum.valueOf(from_unit.toUpperCase()), WeightEnum.valueOf(to_unit.toUpperCase()));
                    System.out.println("\n📦 Вес:");
                    System.out.println("──────────────────────────────────────────");
                    System.out.printf("🔁 %.2f %s = %.2f %s\n\n", value, from_unit, result, to_unit);

                } else if (category.equals(CategoryEnum.LENGTH.getValue())) {
                    LengthConverter converter = new LengthConverter();
                    result = converter.convert(value, LengthEnum.valueOf(from_unit.toUpperCase()), LengthEnum.valueOf(to_unit.toUpperCase()));
                    System.out.println("\n📏 Длина:");
                    System.out.println("──────────────────────────────────────────");
                    System.out.printf("🔁 %.2f %s = %.2f %s\n\n", value, from_unit, result, to_unit);

                } else if (category.equals(CategoryEnum.TEMPERATURE.getValue())) {
                    TemperatureConverter converter = new TemperatureConverter();
                    result = converter.convert(value, TemperatureEnum.valueOf(from_unit.toUpperCase()), TemperatureEnum.valueOf(to_unit.toUpperCase()));
                    System.out.println("\n🌡️ Температура:");
                    System.out.println("──────────────────────────────────────────");
                    System.out.printf("🔁 %.2f %s = %.2f %s\n\n", value, from_unit, result, to_unit);

                } else {
                    System.out.println("\n⚠️ Неизвестная категория: " + category + "\n");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("\n⚠️ Недопустимая единица: " + e.getMessage() + "\n");
            }
        }
        Menu.menu();
    }
}
