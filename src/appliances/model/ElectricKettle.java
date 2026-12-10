package appliances.model;

public class ElectricKettle extends KitchenAppliance {

    private double capacity;

    public ElectricKettle(String name, String manufacturer,
                          int power, int voltage, double capacity) {
        super(name, manufacturer, power, voltage);
        this.capacity = capacity;
    }

    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return super.toString() + ", об'єм: " + capacity + " л";
    }
}