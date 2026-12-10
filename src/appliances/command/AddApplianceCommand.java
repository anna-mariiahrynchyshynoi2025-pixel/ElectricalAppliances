
package appliances.command;

import appliances.model.*;
import appliances.service.ApplianceService;

import java.util.Scanner;

public class AddApplianceCommand implements Command {

    private final ApplianceService service;
    private final Scanner scanner;

    public AddApplianceCommand(ApplianceService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ДОДАВАННЯ ЕЛЕКТРОПРИЛАДУ ===");
            System.out.println("1. Холодильник");
            System.out.println("2. Мікрохвильова піч");
            System.out.println("3. Електрочайник");
            System.out.println("4. Кондиціонер");
            System.out.println("5. Обігрівач");
            System.out.println("6. Пилосос");
            System.out.println("7. Пральна машина");
            System.out.println("8. Телевізор");
            System.out.println("9. Аудіосистема");

            System.out.print("Оберіть тип приладу: ");
            int choice = Integer.parseInt(scanner.nextLine());

            System.out.print("Введіть назву: ");
            String name = scanner.nextLine();

            System.out.print("Введіть виробника: ");
            String manufacturer = scanner.nextLine();

            System.out.print("Введіть потужність (Вт): ");
            int power = Integer.parseInt(scanner.nextLine());

            System.out.print("Введіть напругу (В): ");
            int voltage = Integer.parseInt(scanner.nextLine());

            Appliance appliance;

            switch (choice) {
                case 1:
                    System.out.print("Об'єм холодильника (л): ");
                    int volume = Integer.parseInt(scanner.nextLine());
                    appliance = new Refrigerator(name, manufacturer, power, voltage, volume);
                    break;

                case 2:
                    System.out.print("Об'єм камери (л): ");
                    int chamberVolume = Integer.parseInt(scanner.nextLine());
                    appliance = new Microwave(name, manufacturer, power, voltage, chamberVolume);
                    break;

                case 3:
                    System.out.print("Об'єм чайника (л): ");
                    double kettleCapacity = Double.parseDouble(scanner.nextLine());
                    appliance = new ElectricKettle(name, manufacturer, power, voltage, kettleCapacity);
                    break;

                case 4:
                    System.out.print("Потужність охолодження (BTU): ");
                    int coolingCapacity = Integer.parseInt(scanner.nextLine());
                    appliance = new AirConditioner(name, manufacturer, power, voltage, coolingCapacity);
                    break;

                case 5:
                    System.out.print("Максимальна температура (°C): ");
                    int maxTemperature = Integer.parseInt(scanner.nextLine());
                    appliance = new Heater(name, manufacturer, power, voltage, maxTemperature);
                    break;

                case 6:
                    System.out.print("Місткість контейнера пилососа (л): ");
                    double dustCapacity = Double.parseDouble(scanner.nextLine());
                    appliance = new VacuumCleaner(name, manufacturer, power, voltage, dustCapacity);
                    break;

                case 7:
                    System.out.print("Максимальне завантаження (кг): ");
                    double loadCapacity = Double.parseDouble(scanner.nextLine());
                    appliance = new WashingMachine(name, manufacturer, power, voltage, loadCapacity);
                    break;

                case 8:
                    System.out.print("Діагональ екрана (дюйми): ");
                    double screenSize = Double.parseDouble(scanner.nextLine());
                    appliance = new Television(name, manufacturer, power, voltage, screenSize);
                    break;

                case 9:
                    System.out.print("Кількість динаміків: ");
                    int speakerCount = Integer.parseInt(scanner.nextLine());
                    appliance = new AudioSystem(name, manufacturer, power, voltage, speakerCount);
                    break;

                default:
                    System.out.println("Помилка: невідомий тип приладу.");
                    return;
            }

            service.addAppliance(appliance);
            System.out.println("Електроприлад успішно додано!");

        } catch (NumberFormatException e) {
            System.out.println("Помилка: потрібно вводити числові значення.");
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
