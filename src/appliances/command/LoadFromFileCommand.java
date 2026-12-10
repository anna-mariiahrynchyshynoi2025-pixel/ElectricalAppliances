
package appliances.command;

import appliances.io.ApplianceFileStorage;
import appliances.model.Appliance;
import appliances.service.ApplianceService;

import java.util.List;
import java.util.Scanner;

public class LoadFromFileCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;
    private final ApplianceFileStorage storage;

    public LoadFromFileCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.storage = new ApplianceFileStorage();
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ЗАВАНТАЖЕННЯ ДАНИХ ===");

            System.out.print("Введіть шлях до файлу (Enter — src/appliances.txt): ");
            String filePath = scanner.nextLine().trim();

            if (filePath.isEmpty()) {
                filePath = "src/appliances.txt";
            }

            List<Appliance> loaded = storage.load(filePath);

            int count = 0;

            for (Appliance appliance : loaded) {
                appliance.setPluggedIn(false);
                service.addAppliance(appliance);
                count++;
            }

            System.out.println("Завантажено електроприладів: " + count);

        } catch (Exception e) {
            System.out.println("Помилка завантаження: " + e.getMessage());
        }
    }
}
