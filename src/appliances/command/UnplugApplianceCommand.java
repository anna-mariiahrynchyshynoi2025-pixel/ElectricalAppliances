
package appliances.command;

import appliances.service.ApplianceService;

import java.util.Scanner;

public class UnplugApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public UnplugApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ВІДКЛЮЧЕННЯ ЕЛЕКТРОПРИЛАДУ ===");

            System.out.print("Введіть назву приладу: ");
            String name = scanner.nextLine();

            service.unplug(name);

            System.out.println("Електроприлад успішно відключено!");

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
