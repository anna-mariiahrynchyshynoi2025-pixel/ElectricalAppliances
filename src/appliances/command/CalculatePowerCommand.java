
package appliances.command;

import appliances.service.ApplianceService;

public class CalculatePowerCommand implements Command {

    private final ApplianceService service;

    public CalculatePowerCommand(ApplianceService service) {
        this.service = service;
    }

    @Override
    public void execute() {
        try {
            System.out.println("\n=== ЗАГАЛЬНА ПОТУЖНІСТЬ ===");

            int totalPower = service.calculateTotalPower();

            System.out.println(
                    "Загальна потужність підключених приладів: "
                            + totalPower + " Вт"
            );

        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}
