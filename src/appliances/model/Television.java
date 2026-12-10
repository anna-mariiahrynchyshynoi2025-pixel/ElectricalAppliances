package appliances.model;

public class Television extends EntertainmentAppliance {

    private double screenSize;

    public Television(String name, String manufacturer,
                      int power, int voltage, double screenSize) {
        super(name, manufacturer, power, voltage);
        this.screenSize = screenSize;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(double screenSize) {
        this.screenSize = screenSize;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", діагональ екрана: " + screenSize + " дюймів";
    }
}