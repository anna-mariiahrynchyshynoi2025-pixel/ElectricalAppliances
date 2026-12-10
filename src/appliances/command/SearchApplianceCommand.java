
package appliances.command;

import appliances.model.Appliance;
import appliances.service.ApplianceService;

import java.util.List;
import java.util.Scanner;

public class SearchApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public SearchApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        System.out.println("\n=== ПОШУК ЕЛЕКТРОПРИЛАДІВ ===");
        System.out.println("1. За діапазоном потужності");
        System.out.println("2. За виробником");
        System.out.println("3. За категорією");

        try {
            System.out.print("Оберіть спосіб пошуку: ");
            int choice = Integer.parseInt(scanner.nextLine());

            List<Appliance> results;

            switch (choice) {
                case 1:
                    System.out.print("Мінімальна потужність (Вт): ");
                    int minPower = Integer.parseInt(scanner.nextLine());

                    System.out.print("Максимальна потужність (Вт): ");
                    int maxPower = Integer.parseInt(scanner.nextLine());

                    results = service.searchByPowerRange(minPower, maxPower);
                    break;

                case 2:
                    System.out.print("Введіть виробника: ");
                    String manufacturer = scanner.nextLine();

                    results = service.searchByManufacturer(manufacturer);
                    break;

                case 3:
                    System.out.print("Введіть категорію: ");
                    String category = scanner.nextLine();

                    results = service.searchByCategory(category);
                    break;

                default:
                    System.out.println("Невірний пункт меню.");
                    return;
            }

            if (results.isEmpty()) {
                System.out.println("За вашим запитом нічого не знайдено.");
                return;
            }

            System.out.println("\n=== РЕЗУЛЬТАТИ ПОШУКУ ===");

            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i));
            }

            System.out.println("Знайдено приладів: " + results.size());

        } catch (NumberFormatException e) {
            System.out.println("Помилка: потрібно вводити числові значення.");
        } catch (IllegalArgumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
