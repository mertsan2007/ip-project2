public class User {
    /**
     * Constants
     */
    public static final int MIN_BALANCE_TO_RIDE = 100;

    private String name;
    private int balance;
    private Trip currentTrip;
    private int completedTrips;
    private int totalTripMinutes;

    /**
     * Creates a registered user
     * pre: name != null && initialBalanceCents >= 0
     * @param uName
     * @param ammount
     */
    public User(String uName, int ammount) {
        this.name = uName;
        this.balance = ammount;
        this.currentTrip = null;
        this.completedTrips = 0;
        this.totalTripMinutes = 0;
    }

    /**
     * returns the name of the user
     */
    public String getName(){
        return name;
    }

    /**
     * Returns the balance in euros(double format)
     */
    public double getBalanceEur() {
        return Computations.convertCentsToEur(balance);
    }

    /**
     * Return the balance(cents)
     */
    public int getBalance() {
        return balance;
    }

    /**
     * Tells whether the user is currently riding a bike
     */
    public boolean isRiding() {
        return currentTrip != null;
    }

    /**
     * Returns the ongoing trip
     */
    public Trip getCurrentTrip() {
        return currentTrip;
    }

    /**
     * Returns the number of completed trips
     */
    public int getCompletedTrips() {
        return completedTrips;
    }

    /**
     * Returns the total minutes spent on completed trips
     */
    public int getTotalTripMinutes() {
        return totalTripMinutes;
    }

    /**
     * Adds money to the balance.
     * pre: amount > 0
     */
    public void addBalance(int amount) {
        balance += amount;
    }

    /**
     * Deduct money from the balance
     * pre: amount >= 0
     */
    public void charge(int amount) {
        balance -= amount;
    }

    /**
     * Starts a new trip.
     * pre: !isRiding() && tr != null
     */
    public void startTrip(Trip tr) {
        currentTrip = tr;
    }

    /**
     * Finishes the current trip and updates the user stats
     * pre: isRiding() && !currentTrip.isFinished()
     */
    public void finishTrip(int endTime, int cost) {
        currentTrip.finish(endTime, cost);
        completedTrips++;
        totalTripMinutes += currentTrip.getDuration();
        currentTrip = null;
    }
}
