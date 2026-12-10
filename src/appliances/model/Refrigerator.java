package appliances.model;

public class Refrigerator extends KitchenAppliance {

    private int volume;

    public Refrigerator(String name, String manufacturer,
                        int power, int voltage, int volume) {
        super(name, manufacturer, power, voltage);
        this.volume = volume;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    @Override
    public String toString() {
        return super.toString() + ", об'єм: " + volume + " л";
    }
}