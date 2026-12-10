package appliances.model;

public class AirConditioner extends ClimateAppliance {

    private int coolingCapacityBtu;

    public AirConditioner(
            String name,
            String manufacturer,
            int power,
            int voltage,
            int coolingCapacityBtu
    ) {
        super(name, manufacturer, power, voltage);
        this.coolingCapacityBtu = coolingCapacityBtu;
    }

    public int getCoolingCapacityBtu() {
        return coolingCapacityBtu;
    }

    public void setCoolingCapacityBtu(int coolingCapacityBtu) {
        this.coolingCapacityBtu = coolingCapacityBtu;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", холодопродуктивність: "
                + coolingCapacityBtu + " BTU";
    }
}