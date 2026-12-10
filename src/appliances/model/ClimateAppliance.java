package appliances.model;

public abstract class ClimateAppliance extends Appliance {

    public ClimateAppliance(String name, String manufacturer,
                            int power, int voltage) {
        super(name, manufacturer, power, voltage);
    }

    @Override
    public String getCategory() {
        return "Кліматичний електроприлад";
    }
}