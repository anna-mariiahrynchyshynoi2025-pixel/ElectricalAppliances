
package appliances.command;

import appliances.model.Appliance;
import appliances.service.ApplianceService;

import java.util.List;

public class ShowAppliancesCommand implements Command {

    private final ApplianceService service;

    public ShowAppliancesCommand(ApplianceService service) {
        this.service = service;
    }

    @Override
    public void execute() {
        System.out.println("\n=== СПИСОК ЕЛЕКТРОПРИЛАДІВ ===");

        List<Appliance> appliances = service.getAllAppliances();

        if (appliances.isEmpty()) {
            System.out.println("Список електроприладів порожній.");
            return;
        }

        for (int i = 0; i < appliances.size(); i++) {
            System.out.println("\n" + (i + 1) + ". " + appliances.get(i));
        }

        System.out.println("\nУсього приладів: " + appliances.size());
    }
}
