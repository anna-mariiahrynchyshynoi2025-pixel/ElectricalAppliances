
package appliances.command;

import appliances.model.Appliance;
import appliances.service.ApplianceService;

import java.util.List;
import java.util.Scanner;

public class SortByPowerCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public SortByPowerCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== СОРТУВАННЯ ЗА ПОТУЖНІСТЮ ===");
            System.out.println("1. За зростанням");
            System.out.println("2. За спаданням");

            System.out.print("Оберіть спосіб сортування: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice != 1 && choice != 2) {
                System.out.println("Невірний вибір.");
                return;
            }

            List<Appliance> sorted =
                    service.sortByPower(choice == 1);

            if (sorted.isEmpty()) {
                System.out.println("Список електроприладів порожній.");
                return;
            }

            System.out.println("\n=== ВІДСОРТОВАНИЙ СПИСОК ===");

            for (int i = 0; i < sorted.size(); i++) {
                System.out.println((i + 1) + ". " + sorted.get(i));
            }

        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть число 1 або 2.");
        }
    }
}
