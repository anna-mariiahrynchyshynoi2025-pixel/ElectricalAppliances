package appliances.model;

public abstract class EntertainmentAppliance extends Appliance {

    public EntertainmentAppliance(String name, String manufacturer,
                                  int power, int voltage) {
        super(name, manufacturer, power, voltage);
    }

    @Override
    public String getCategory() {
        return "Розважальний електроприлад";
    }
}