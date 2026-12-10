
package appliances.service;

import appliances.model.Appliance;
import appliances.model.Apartment;

import java.util.List;
import java.util.ArrayList;

public class ApplianceService {

    private final Apartment apartment;
    private final ApplianceSorter sorter;
    private final ApplianceSearcher searcher;

    public ApplianceService(Apartment apartment) {
        if (apartment == null) {
            throw new IllegalArgumentException(
                    "Квартира не може бути null."
            );
        }

        this.apartment = apartment;
        this.sorter = new ApplianceSorter();
        this.searcher = new ApplianceSearcher();
    }

    public void addAppliance(Appliance appliance) {
        validateAppliance(appliance);

        if (apartment.findApplianceByName(appliance.getName()) != null) {
            throw new IllegalArgumentException(
                    "Прилад із такою назвою вже існує."
            );
        }

        apartment.addAppliance(appliance);
    }

    public void removeAppliance(String name) {
        Appliance appliance = findByName(name);
        apartment.removeAppliance(appliance);
    }

    public void editAppliance(
            String oldName,
            String newName,
            String manufacturer,
            int power,
            int voltage
    ) {
        Appliance appliance = findByName(oldName);

        if (newName == null || newName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Назва не може бути порожньою."
            );
        }

        Appliance existing = apartment.findApplianceByName(newName);

        if (existing != null && existing != appliance) {
            throw new IllegalArgumentException(
                    "Прилад із такою назвою вже існує."
            );
        }

        validatePower(power);
        validateVoltage(voltage);

        if (manufacturer == null || manufacturer.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Виробник не може бути порожнім."
            );
        }

        appliance.setName(newName.trim());
        appliance.setManufacturer(manufacturer.trim());
        appliance.setPower(power);
        appliance.setVoltage(voltage);
    }

    public void plugIn(String name) {
        apartment.plugInAppliance(findByName(name));
    }

    public void unplug(String name) {
        apartment.unplugAppliance(findByName(name));
    }

    public int calculateTotalPower() {
        return apartment.calculateTotalPower();
    }

    public List<Appliance> getAllAppliances() {
        return new ArrayList<>(apartment.getAppliances());
    }

    public List<Appliance> sortByPower(boolean ascending) {
        if (ascending) {
            return sorter.sortAscending(getAllAppliances());
        }

        return sorter.sortDescending(getAllAppliances());
    }

    public List<Appliance> searchByPowerRange(
            int minPower,
            int maxPower
    ) {
        return searcher.searchByPower(
                getAllAppliances(), minPower, maxPower
        );
    }

    public List<Appliance> searchByManufacturer(String manufacturer) {
        return searcher.searchByManufacturer(
                getAllAppliances(), manufacturer
        );
    }

    public List<Appliance> searchByCategory(String category) {
        return searcher.searchByCategory(
                getAllAppliances(), category
        );
    }

    private Appliance findByName(String name) {
        Appliance appliance = apartment.findApplianceByName(name);

        if (appliance == null) {
            throw new IllegalArgumentException(
                    "Електроприлад не знайдено: " + name
            );
        }

        return appliance;
    }

    private void validateAppliance(Appliance appliance) {
        if (appliance == null) {
            throw new IllegalArgumentException(
                    "Електроприлад не може бути null."
            );
        }

        if (appliance.getName() == null
                || appliance.getName().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Назва не може бути порожньою."
            );
        }

        if (appliance.getManufacturer() == null
                || appliance.getManufacturer().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Виробник не може бути порожнім."
            );
        }

        validatePower(appliance.getPower());
        validateVoltage(appliance.getVoltage());
    }

    private void validatePower(int power) {
        if (power < 1 || power > 10000) {
            throw new IllegalArgumentException(
                    "Потужність має бути від 1 до 10000 Вт."
            );
        }
    }

    private void validateVoltage(int voltage) {
        if (voltage < 1 || voltage > 400) {
            throw new IllegalArgumentException(
                    "Напруга має бути від 1 до 400 В."
            );
        }
    }
}
