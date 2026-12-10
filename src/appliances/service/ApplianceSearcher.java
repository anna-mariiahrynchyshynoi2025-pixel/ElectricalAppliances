package appliances.service;

import appliances.model.Appliance;

import java.util.ArrayList;
import java.util.List;

public class ApplianceSearcher {

    public List<Appliance> searchByPower(
            List<Appliance> appliances,
            int minPower,
            int maxPower
    ) {
        if (minPower < 1 || maxPower > 10000 || minPower > maxPower) {
            throw new IllegalArgumentException(
                    "Некоректний діапазон потужності."
            );
        }

        List<Appliance> result = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance.getPower() >= minPower
                    && appliance.getPower() <= maxPower) {
                result.add(appliance);
            }
        }

        return result;
    }

    public List<Appliance> searchByCategory(
            List<Appliance> appliances,
            String category
    ) {
        List<Appliance> result = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance.getCategory().equalsIgnoreCase(category)) {
                result.add(appliance);
            }
        }

        return result;
    }

    public List<Appliance> searchByManufacturer(
            List<Appliance> appliances,
            String manufacturer
    ) {
        List<Appliance> result = new ArrayList<>();

        for (Appliance appliance : appliances) {
            if (appliance.getManufacturer()
                    .equalsIgnoreCase(manufacturer)) {
                result.add(appliance);
            }
        }

        return result;
    }
}