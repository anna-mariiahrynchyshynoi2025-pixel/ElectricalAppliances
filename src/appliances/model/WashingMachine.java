package appliances.model;

public class WashingMachine extends CleaningAppliance {

    private double loadCapacity;

    public WashingMachine(String name, String manufacturer,
                          int power, int voltage, double loadCapacity) {
        super(name, manufacturer, power, voltage);
        this.loadCapacity = loadCapacity;
    }

    public double getLoadCapacity() {
        return loadCapacity;
    }

    public void setLoadCapacity(double loadCapacity) {
        this.loadCapacity = loadCapacity;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", завантаження: " + loadCapacity + " кг";
    }
}