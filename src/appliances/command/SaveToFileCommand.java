
package appliances.command;

import appliances.io.ApplianceFileStorage;
import appliances.service.ApplianceService;

import java.util.Scanner;

public class SaveToFileCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;
    private final ApplianceFileStorage storage;

    public SaveToFileCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.storage = new ApplianceFileStorage();
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ЗБЕРЕЖЕННЯ ДАНИХ ===");

            System.out.print("Введіть шлях до файлу (Enter — src/appliances.txt): ");
            String filePath = scanner.nextLine().trim();

            if (filePath.isEmpty()) {
                filePath = "src/appliances.txt";
            }

            storage.save(service.getAllAppliances(), filePath);

            System.out.println("Дані успішно збережено у файл: " + filePath);

        } catch (Exception e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }
}
