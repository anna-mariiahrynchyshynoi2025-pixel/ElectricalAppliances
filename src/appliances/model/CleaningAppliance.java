package appliances.model;

public abstract class CleaningAppliance extends Appliance {

    public CleaningAppliance(String name, String manufacturer,
                             int power, int voltage) {
        super(name, manufacturer, power, voltage);
    }

    @Override
    public String getCategory() {
        return "Прилад для прибирання";
    }
}
