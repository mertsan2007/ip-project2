public class Bike {
    /**
     * Constants
     */
    public final static int BATTERY_MAX = 100;
    public final static int MIN_BATTERY_TO_RIDE = 20;

    private static final int MINUTES_PER_BATTERY_PTS = 5;

    private final String bikeId;
    private int batteryPercentage;
    private int batteryTimestamp;
    private boolean isParked;

    public Bike(String bikeId) {
        this.bikeId = bikeId;
        this.batteryPercentage = BATTERY_MAX;
        this.batteryTimestamp = 0;
        this.isParked = true;
    }

    /**
     * Returns the bike id
     */
    public String getBikeId() {
        return bikeId;
    }

    /**
     * Tell whether the bike is currently parked
     */
    public boolean isParked() {
        return isParked;
    }

    /**
     * Returns the battery percentage at a given time
     * pre: timestamp >= 0
     * @param timestamp
     */
    public int getBatteryAt(int timestamp) {
        if (!isParked) {
            return batteryPercentage;
        }
        int elapsed = timestamp - batteryTimestamp;
        if (elapsed < 0) {
            elapsed = 0;
        }
        return Math.min(BATTERY_MAX, batteryPercentage + elapsed);
    }

    /**
     * Starts a ride at the given time
     * pre: isParked && timestamp >= 0
     * @param timestamp
     */
    public void startRide(int timestamp) {
        batteryPercentage = getBatteryAt(timestamp);
        batteryTimestamp = timestamp;
        isParked = false;
    }

    /**
     * Ends a ride
     * pre: !isParked && timestamp >= batteryTimestamp
     * @param timestamp
     */
    public void finishRide(int timestamp) {
        int duration = timestamp - batteryTimestamp;
        int consumed = duration / MINUTES_PER_BATTERY_PTS;
        batteryPercentage = Math.max(0, batteryPercentage - consumed);
        batteryTimestamp = timestamp;
        isParked = true;
    }
}
