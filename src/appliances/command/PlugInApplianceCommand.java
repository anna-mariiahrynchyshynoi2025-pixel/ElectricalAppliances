
package appliances.command;

import appliances.service.ApplianceService;

import java.util.Scanner;

public class PlugInApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public PlugInApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ПІДКЛЮЧЕННЯ ЕЛЕКТРОПРИЛАДУ ===");

            System.out.print("Введіть назву приладу: ");
            String name = scanner.nextLine();

            service.plugIn(name);

            System.out.println("Електроприлад успішно підключено!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}


