package appliances.service;

import appliances.model.Appliance;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ApplianceSorter {

    public List<Appliance> sortAscending(List<Appliance> appliances) {
        List<Appliance> sorted = new ArrayList<>(appliances);

        sorted.sort(Comparator.comparingInt(Appliance::getPower));

        return sorted;
    }

    public List<Appliance> sortDescending(List<Appliance> appliances) {
        List<Appliance> sorted = new ArrayList<>(appliances);

        sorted.sort(
                Comparator.comparingInt(Appliance::getPower).reversed()
        );

        return sorted;
    }
}