
package appliances.command;

import appliances.service.ApplianceService;

import java.util.Scanner;

public class EditApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public EditApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== РЕДАГУВАННЯ ЕЛЕКТРОПРИЛАДУ ===");

            System.out.print("Введіть поточну назву приладу: ");
            String oldName = scanner.nextLine();

            System.out.print("Введіть нову назву: ");
            String newName = scanner.nextLine();

            System.out.print("Введіть нового виробника: ");
            String manufacturer = scanner.nextLine();

            System.out.print("Введіть нову потужність (Вт): ");
            int power = Integer.parseInt(scanner.nextLine());

            System.out.print("Введіть нову напругу (В): ");
            int voltage = Integer.parseInt(scanner.nextLine());

            service.editAppliance(
                    oldName,
                    newName,
                    manufacturer,
                    power,
                    voltage
            );

            System.out.println("Електроприлад успішно відредаговано!");

        } catch (NumberFormatException e) {
            System.out.println("Помилка: потужність і напруга мають бути числами.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
