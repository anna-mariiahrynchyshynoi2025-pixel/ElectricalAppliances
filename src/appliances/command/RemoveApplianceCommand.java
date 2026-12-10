
package appliances.command;

import appliances.service.ApplianceService;

import java.util.Scanner;

public class RemoveApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public RemoveApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ВИДАЛЕННЯ ЕЛЕКТРОПРИЛАДУ ===");

            System.out.print("Введіть назву приладу для видалення: ");
            String name = scanner.nextLine();

            service.removeAppliance(name);

            System.out.println("Електроприлад успішно видалено!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
