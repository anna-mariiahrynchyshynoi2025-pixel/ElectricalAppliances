package appliances.model;

public class VacuumCleaner extends CleaningAppliance {

    private double dustContainerCapacity;

    public VacuumCleaner(String name, String manufacturer,
                         int power, int voltage, double dustContainerCapacity) {
        super(name, manufacturer, power, voltage);
        this.dustContainerCapacity = dustContainerCapacity;
    }

    public double getDustContainerCapacity() {
        return dustContainerCapacity;
    }

    public void setDustContainerCapacity(double dustContainerCapacity) {
        this.dustContainerCapacity = dustContainerCapacity;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", об'єм пилозбірника: " + dustContainerCapacity + " л";
    }
}
