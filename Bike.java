public class Bike {
    public final static int BATTERY_MAX = 100;

    private int batteryPercentage;
    private boolean isParked;
    private String bikeId;

    public Bike(String bikeId) {
        this.bikeId = bikeId;
        this.batteryPercentage = BATTERY_MAX;
        this.isParked = false;
    }

    public int getBattery(){
        return batteryPercentage;
    }

    public String getBikeId() {
        return bikeId;
    }

    public boolean getIsParked(){
        return  isParked;
    }

    
}
