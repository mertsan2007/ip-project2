public class StationController {
    /**
     * Constants
     */
    private final static String STATION_EXIST_ERROR_MSG = "Station %s already exists.\n";
    public final static String BIKE_EXIST_ERROR_MSG = "Bike %s already exists.\n";
    private final static String STATION_CREATION_ERROR_MSG = "Station %s cannot be created with %d docking stations.\n";
    private final static String STATION_INVALID_ERROR_MSG = "Station %s not found.\n";
    private final static String STATION_UNAVAILABLE_BIKE_ERROR_MSG = "No bike available.\n";
    public final static String STATION_FULL_ERROR_MSG = "Station %s does not have available docks.\n";
    public final static String STATION_EMPTY_ERROR_MSG = "Station %s has no bikes.\n";
    public final static String STATION_CREATED_MSG = "Station %s is available with %d docking stations.\n";
    public final static String BIKE_ADDED_MSG = "Station %s now has bike %s in one of its docking stations.\n";
    public final static String BIKE_PICKED_MSG = "Bike %s unlocked.\n";
    private final static String STATION_RETURN_FULL_ERROR_MSG = "Station %s is full.\n";
    private final static String USER_NOT_RIDING_ERROR_MSG = "User %s is not riding.\n";
    public final static String BIKE_RETURNED_MSG = "Bike returned. Cost: %.2f euros.\n";
    public final static String STATION_STATUS_MSG = "%s: %d/%d docks occupied.\n";
    public final static String BIKE_STATUS_MSG = "%s, %d%%.\n";
    private final static int MIN_CAPACITY = 1;

    public static Station[] stationsList;
    public static int stationCount;

    public static String[] bikeIdsRegisteredGlobal;
    public static int bikeCountGlobal;

    /**
     * Initializes the stations list and count
     */
    public static void initStations() {
        stationsList = new Station[Computations.DEFAULT_ARRAY_SIZE];
        bikeIdsRegisteredGlobal = new String[Computations.DEFAULT_ARRAY_SIZE];
        stationCount = 0;
        bikeCountGlobal = 0;
    }

    /**
     * Grows the stations array when it reaches its capacity
     */
    private static void growStations() {
        Station[] newStationsList = new Station[stationsList.length * Computations.ARRAY_GROWTH_FACTOR];
        for (int i = 0; i < stationsList.length; i++) {
            newStationsList[i] = stationsList[i];
        }
        stationsList = newStationsList;
    }

    /**
     * Grows the bikes array when it reaches its capacity
     */
    public static void growBikes() {
        String[] newBikeIdsList = new String[bikeIdsRegisteredGlobal.length * Computations.ARRAY_GROWTH_FACTOR];
        for (int i = 0; i < bikeIdsRegisteredGlobal.length; i++) {
            newBikeIdsList[i] = bikeIdsRegisteredGlobal[i];
        }
        bikeIdsRegisteredGlobal = newBikeIdsList;
    }

    /**
     * Creates a new station
     * pre: newStationName != null
     * @param newStationName
     * @param newStationCapacity
     */
    public static void createStation(String newStationName, int newStationCapacity) {
        if (findStationIndex(newStationName) != Computations.ARRAY_FIND_NOT_FOUND)
            System.out.printf(STATION_EXIST_ERROR_MSG, newStationName);
        else if (newStationCapacity < MIN_CAPACITY)
           System.out.printf(STATION_CREATION_ERROR_MSG, newStationName, newStationCapacity);
        else {
            if (stationCount == stationsList.length)
                growStations();
            stationsList[stationCount++] = new Station(newStationName, newStationCapacity);
            System.out.printf(STATION_CREATED_MSG, newStationName, newStationCapacity);
        }
    }

    /**
     * Adds a bike to a station
     * pre: newBikeId != null && stationName != null
     * @param newBikeId
     * @param stationName
     */
    public static void addBikeToStation(String newBikeId, String stationName) {
        int stationIndex = findStationIndex(stationName);
        if (isBikeExists(newBikeId))
            System.out.printf(BIKE_EXIST_ERROR_MSG, newBikeId);
        else if (stationIndex == Computations.ARRAY_FIND_NOT_FOUND)
            System.out.printf(STATION_INVALID_ERROR_MSG, stationName);
	    else {
            Station station = stationsList[stationIndex];
            if (station.isFull()) {
                System.out.printf(STATION_FULL_ERROR_MSG, stationName);
                return;
            }
            station.addBike(new Bike(newBikeId));
            registerBike(newBikeId);
            System.out.printf(BIKE_ADDED_MSG, stationName, newBikeId);
        }
    }

    /**
     * Lets a user pick up a bike from a station.
     * pre: userName != null && stationName != null && timestamp >= 0
     * @param userName
     * @param stationName
     * @param timestamp
     */
    public static void pickupBikeFromStation(String userName, String stationName, int timestamp) {
        User user = AccountManager.findUser(userName);
        int stationIndex = findStationIndex(stationName);
        if (user == null)
            System.out.printf(AccountManager.USER_NOT_FOUND_ERROR_MSG, userName);
        else if (stationIndex == Computations.ARRAY_FIND_NOT_FOUND)
            System.out.printf(STATION_INVALID_ERROR_MSG, stationName);
        else if (user.isRiding())
            System.out.printf(AccountManager.USER_ALREADY_RIDING_ERROR_MSG, userName);
        else if (user.getBalance() < User.MIN_BALANCE_TO_RIDE)
            System.out.printf(AccountManager.USER_INSUFFICIENT_BALANCE_MSG);
        else {
            Station station = stationsList[stationIndex];
            Bike bike = station.findBikeToPickup(timestamp);
            if (bike == null) {
                System.out.printf(STATION_UNAVAILABLE_BIKE_ERROR_MSG);
                return;
            }
    
            station.removeBike(bike.getBikeId());
            bike.startRide(timestamp);
            user.startTrip(new Trip(bike, timestamp));
            System.out.printf(BIKE_PICKED_MSG, bike.getBikeId());
        }
    }

    /**
     * Returns bike to a station.
     * pre: userName != null && stationName != null && timestamp >= 0
     * @param userName
     * @param stationName
     * @param timestamp
     */
    public static void returnBikeToStation(String userName, String stationName, int timestamp) {
        User user = AccountManager.findUser(userName);
        int stationIndex = findStationIndex(stationName);
        if (user == null)
            System.out.printf(AccountManager.USER_NOT_FOUND_ERROR_MSG, userName);
        else if (stationIndex == Computations.ARRAY_FIND_NOT_FOUND)
            System.out.printf(STATION_INVALID_ERROR_MSG, stationName);
        else if (!user.isRiding())
            System.out.printf(USER_NOT_RIDING_ERROR_MSG, userName);
        else {
            Station station = stationsList[stationIndex];
            if (station.isFull()) {
                System.out.printf(STATION_RETURN_FULL_ERROR_MSG, stationName);
                return;
            }

            Trip trip = user.getCurrentTrip();
            int duration = timestamp - trip.getStartTime();
            int cost = Computations.tripCostCents(duration);
            Bike bike = trip.getBike();

            user.charge(cost);
            user.finishTrip(timestamp, cost);
            bike.finishRide(timestamp);
            station.addBike(bike);
            System.out.printf(BIKE_RETURNED_MSG, Computations.convertCentsToEur(cost));
        }
    }

    /**
     * Prints the state of a station at a given time
     * pre: stationName != null && timestamp >= 0
     * @param stationName
     * @param timestamp
     */
    public static void showStation(String stationName, int timestamp) {
        int stationIndex = findStationIndex(stationName);
        if (stationIndex == Computations.ARRAY_FIND_NOT_FOUND) {
            System.out.printf(STATION_INVALID_ERROR_MSG, stationName);
            return;
        }
        
        Station station = stationsList[stationIndex];

        if (station.isEmpty())
            System.out.printf(STATION_EMPTY_ERROR_MSG, stationName);
        else {
            Bike[] sortedBikes = station.getBikesSortedAt(timestamp);
            System.out.printf(STATION_STATUS_MSG, station.getName(), station.getBikeCount(), station.getCapacity());
            
            for (int i = 0; i < sortedBikes.length; i++) {
                Bike bike = sortedBikes[i];
                System.out.printf(BIKE_STATUS_MSG, bike.getBikeId(), bike.getBatteryAt(timestamp));
            }
        }

    }

    /**
     * Finds the index of station in the stations list
     * pre: name != null
     * @param name
     */
    private static int findStationIndex(String name) {
        for (int i = 0; i < stationCount; i++) {
            if (stationsList[i].getName().equals(name)) {
                return i;
            }
        }
        return Computations.ARRAY_FIND_NOT_FOUND;
    }

    /**
     * Checks if the bike already exists
     * pre: bikeId != null
     * @param bikeId
     */
    private static boolean isBikeExists(String bikeId) {
        for (int i = 0; i < bikeCountGlobal; i++) {
            if (bikeIdsRegisteredGlobal[i].equals(bikeId)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Records a new bike
     * pre: newBikeId != null
     * @param newBikeId
     */
    private static void registerBike(String newBikeId) {
        if (bikeCountGlobal == bikeIdsRegisteredGlobal.length) {
            growBikes();
        }
        bikeIdsRegisteredGlobal[bikeCountGlobal++] = newBikeId;
    }
}
