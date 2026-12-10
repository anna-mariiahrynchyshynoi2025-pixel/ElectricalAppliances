package appliances.model;

public class Microwave extends KitchenAppliance {

    private int capacity;

    public Microwave(String name, String manufacturer,
                     int power, int voltage, int capacity) {
        super(name, manufacturer, power, voltage);
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return super.toString() + ", об'єм камери: " + capacity + " л";
    }
}