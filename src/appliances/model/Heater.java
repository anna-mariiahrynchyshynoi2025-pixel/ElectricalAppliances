package appliances.model;

public class Heater extends ClimateAppliance {

    private int maxTemperature;

    public Heater(
            String name,
            String manufacturer,
            int power,
            int voltage,
            int maxTemperature
    ) {
        super(name, manufacturer, power, voltage);
        this.maxTemperature = maxTemperature;
    }

    public int getMaxTemperature() {
        return maxTemperature;
    }

    public void setMaxTemperature(int maxTemperature) {
        this.maxTemperature = maxTemperature;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", максимальна температура: "
                + maxTemperature + " °C";
    }
}