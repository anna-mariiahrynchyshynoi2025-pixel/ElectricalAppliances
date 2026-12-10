package appliances.model;

import java.util.ArrayList;
import java.util.List;

public class Apartment {
    private final List<Appliance> appliances;
    private final List<PowerOutlet> outlets;

    public Apartment(int outletCount) {
        if (outletCount < 1) {
            throw new IllegalArgumentException(
                    "Кількість розеток має бути більшою за 0."
            );
        }

        appliances = new ArrayList<>();
        outlets = new ArrayList<>();

        for (int i = 1; i <= outletCount; i++) {
            outlets.add(new PowerOutlet(i));
        }
    }

    public List<Appliance> getAppliances() {
        return appliances;
    }

    public List<PowerOutlet> getOutlets() {
        return outlets;
    }

    public void addAppliance(Appliance appliance) {
        if (appliance == null) {
            throw new IllegalArgumentException(
                    "Електроприлад не може бути null."
            );
        }

        appliances.add(appliance);
    }

    public void removeAppliance(Appliance appliance) {
        if (appliance == null || !appliances.contains(appliance)) {
            throw new IllegalArgumentException(
                    "Електроприлад не знайдено."
            );
        }

        if (appliance.isPluggedIn()) {
            throw new IllegalStateException(
                    "Перед видаленням потрібно відключити прилад."
            );
        }

        appliances.remove(appliance);
    }

    public void plugInAppliance(Appliance appliance) {
        if (appliance == null || !appliances.contains(appliance)) {
            throw new IllegalArgumentException(
                    "Електроприлад не знайдено в квартирі."
            );
        }

        for (PowerOutlet outlet : outlets) {
            if (outlet.isFree()) {
                outlet.connect(appliance);
                System.out.println(
                        "Прилад підключено до розетки №"
                                + outlet.getNumber() + "."
                );
                return;
            }
        }

        throw new IllegalStateException(
                "Немає вільних розеток."
        );
    }

    public void unplugAppliance(Appliance appliance) {
        if (appliance == null || !appliances.contains(appliance)) {
            throw new IllegalArgumentException(
                    "Електроприлад не знайдено в квартирі."
            );
        }

        for (PowerOutlet outlet : outlets) {
            if (outlet.getConnectedAppliance() == appliance) {
                outlet.disconnect();
                System.out.println("Прилад відключено.");
                return;
            }
        }

        throw new IllegalStateException(
                "Цей прилад не підключений."
        );
    }

    public int calculateTotalPower() {
        int totalPower = 0;

        for (Appliance appliance : appliances) {
            if (appliance.isPluggedIn()) {
                totalPower += appliance.getPower();
            }
        }

        return totalPower;
    }

    public Appliance findApplianceByName(String name) {
        for (Appliance appliance : appliances) {
            if (appliance.getName().equalsIgnoreCase(name)) {
                return appliance;
            }
        }

        return null;
    }
}