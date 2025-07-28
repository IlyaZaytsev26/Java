package ui;

import enums.DataTypeEnum;
import utils.Checker;

public class Menu {
    public static void menu(){
        System.out.println("\n╔════════════════════════════════╗");
        System.out.println("║           MAIN MENU            ║");
        System.out.println("╠════════════════════════════════╣");
        System.out.println("║  0 - HELP                      ║");
        System.out.println("║  1 - LAUNCH APP                ║");
        System.out.println("║  2 - EXIT                      ║");
        System.out.println("╚════════════════════════════════╝");
        System.out.print("Ваш выбор: ");

        int choose = 0;
        try{
            choose = (int) Checker.checks_Input(DataTypeEnum.INTEGER, false, "");
        }catch (NumberFormatException e){
            System.out.println("Invalid choice");
            menu();
        }

        switch(choose){
            case 0:
                System.out.println("|--------------------------------------------------|");
                System.out.println("|               UNIT CONVERTER APP                 |");
                System.out.println("|--------------------------------------------------|");
                System.out.println("| Программа выполняет конвертацию единиц:          |");
                System.out.println("| - Длины: METER, KILOMETER, MILE                  |");
                System.out.println("| - Температуры: CELSIUS, FAHRENHEIT, KELVIN       |");
                System.out.println("| - Массы: KILOGRAM, POUND, OUNCE                  |");
                System.out.println("|                                                  |");
                System.out.println("| Формат ввода:                                    |");
                System.out.println("| category value from_unit to_unit                 |");
                System.out.println("| Пример: length 5 MILE KILOMETER                  |");
                System.out.println("| Вывод: 5.00 MILE = 8.05 KILOMETER                |");
                System.out.println("|--------------------------------------------------|");
                break;
            case 1:
                App.app();
                break;
            case 2:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice. Pick a number from 0 to 2.");
        }
        menu();
    }

}
