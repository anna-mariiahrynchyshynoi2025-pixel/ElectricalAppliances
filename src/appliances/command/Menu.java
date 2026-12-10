
package appliances.command;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {

    private final Map<Integer, Command> commands = new HashMap<>();
    private final Scanner scanner;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    public void addCommand(int number, Command command) {
        commands.put(number, command);
    }

    public void show() {
        System.out.println("\n===== МЕНЮ ДОМАШНІХ ЕЛЕКТРОПРИЛАДІВ =====");
        System.out.println("1. Додати електроприлад");
        System.out.println("2. Редагувати електроприлад");
        System.out.println("3. Видалити електроприлад");
        System.out.println("4. Показати всі електроприлади");
        System.out.println("5. Увімкнути електроприлад у розетку");
        System.out.println("6. Вимкнути електроприлад із розетки");
        System.out.println("7. Підрахувати споживану потужність");
        System.out.println("8. Відсортувати прилади за потужністю");
        System.out.println("9. Пошук електроприладу");
        System.out.println("10. Зберегти дані у файл");
        System.out.println("11. Завантажити дані з файлу");
        System.out.println("12. Довідка");
        System.out.println("0. Вихід");
        System.out.print("Оберіть пункт меню: ");
    }

    public void run() {
        while (true) {
            show();

            int choice;

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть номер пункту меню.");
                continue;
            }

            if (choice == 0) {
                System.out.println("Завершення роботи програми.");
                break;
            }

            Command command = commands.get(choice);

            if (command != null) {
                command.execute();
            } else {
                System.out.println("Невірний пункт меню. Спробуйте ще раз.");
            }
        }
    }
}
