public class Trip {
    private final Bike bike;
    private final int startTime;
    private int duration;
    private int cost;
    private boolean finished;

    /**
     * Creates an ongoing trip.
     * pre: bike != null && startTime >= 0
     * @param bike
     * @param startTime
     */
    public Trip(Bike bike, int startTime) {
        this.bike = bike;
        this.startTime = startTime;
        this.duration = 0;
        this.cost = 0;
        this.finished = false;
    }

    /**
     * Returns the bike used in the trip.
     */
    public Bike getBike() {
        return bike;
    }

    /**
     * Returns the start time.
     */
    public int getStartTime() {
        return startTime;
    }

    /**
     * Returns the duration of the trip
     */
    public int getDuration(){
        return duration;
    }

    /**
     * Returns the cost of the trip.
     */
    public int getCost(){
        return cost;
    }

    /**
     * Tell whether the trip have ended
     */
    public boolean isFinished() {
        return finished;
    }

    /**
     * Finish trip.
     * pre: !finished && endTime >= startTime && cost >= 0
     * @param endTime
     * @param cost
     */
    public void finish(int endTime, int cost) {
        this.duration = endTime - startTime;
        this.cost = cost;
        this.finished = true;
    }
}
