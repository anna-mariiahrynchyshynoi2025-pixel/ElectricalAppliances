package appliances.model;

public abstract class KitchenAppliance extends Appliance {

    public KitchenAppliance(String name, String manufacturer,
                            int power, int voltage) {
        super(name, manufacturer, power, voltage);
    }

    @Override
    public String getCategory() {
        return "Кухонний електроприлад";
    }
}