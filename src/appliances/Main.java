
package appliances;

import appliances.command.*;
import appliances.model.Apartment;
import appliances.service.ApplianceService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Apartment apartment = new Apartment(5);
        ApplianceService service = new ApplianceService(apartment);

        Menu menu = new Menu(scanner);

        menu.addCommand(1, new AddApplianceCommand(service, scanner));
        menu.addCommand(2, new EditApplianceCommand(service, scanner));
        menu.addCommand(3, new RemoveApplianceCommand(service, scanner));
        menu.addCommand(4, new ShowAppliancesCommand(service));
        menu.addCommand(5, new PlugInApplianceCommand(service, scanner));
        menu.addCommand(6, new UnplugApplianceCommand(service, scanner));
        menu.addCommand(7, new CalculatePowerCommand(service));
        menu.addCommand(8, new SortByPowerCommand(service, scanner));
        menu.addCommand(9, new SearchApplianceCommand(service, scanner));
        menu.addCommand(10, new SaveToFileCommand(service, scanner));
        menu.addCommand(11, new LoadFromFileCommand(service, scanner));
        menu.addCommand(12, new HelpCommand());

        menu.run();

        scanner.close();
    }
}
