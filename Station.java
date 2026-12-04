public class Station {
    private String name;
    private int capacity;
    private Bike[] bikesList;
    private int bikeCount;

    public Station(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.bikesList = new Bike[capacity];
        this.bikeCount = 0;
    }

    /**
     * Returns the name of the station
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the number of docks in the station
     */
    public int getCapacity() {
        return capacity;
    }

    /**
     * Returns the number of bikes parked at the station
     */
    public int getBikeCount() {
        return bikeCount;
    }

    /**
     * Tells whether the station has no free docks
     */
    public boolean isFull() {
        return bikeCount == capacity;
    }

    /**
     * Tells if the station has no parked bikes.
     */
    public boolean isEmpty() {
        return bikeCount == 0;
    }

    /**
     * Parks a bike at the station
     * pre: bike != null && !isFull()
     * @param bike
     */
    public void addBike(Bike bike) {
        bikesList[bikeCount++] = bike;
    }

    /**
     * Removes a parked bike from the station.
     * @param bikeId
     */
    public Bike removeBike(String bikeId) {
        for (int i = 0; i < bikeCount; i++) {
            if (bikesList[i].getBikeId().equals(bikeId)) {
                Bike removed = bikesList[i];
                for (int j = i; j < bikeCount - 1; j++) {
                    bikesList[j] = bikesList[j + 1];
                }
                bikeCount--;
                bikesList[bikeCount] = null;
                return removed;
            }
        }
        return null;
    }

    /**
     * Chooses the bike to pick up at a given time
     * pre: timestamp >= 0
     * @param timestamp
     */
    public Bike findBikeToPickup(int timestamp) {
        Bike bestBike = null;
        int bestBattery = -1;

        for (int i = 0; i < bikeCount; i++) {
            Bike candidate = bikesList[i];
            int battery = candidate.getBatteryAt(timestamp);
            if (battery < Bike.MIN_BATTERY_TO_RIDE) {
                continue;
            }
            if (bestBike == null
                    || battery > bestBattery
                    || (battery == bestBattery
                        && candidate.getBikeId().compareTo(bestBike.getBikeId()) < 0)) {
                bestBike = candidate;
                bestBattery = battery;
            }
        }
        return bestBike;
    }

    /**
     * Returns the parked bikes called by the station command
     * pre: timestamp >= 0
     * @param timestamp
     */
    public Bike[] getBikesSortedAt(int timestamp) {
        Bike[] sorted = new Bike[bikeCount];
        for (int i = 0; i < bikeCount; i++) {
            sorted[i] = bikesList[i];
        }

        for (int i = 0; i < sorted.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < sorted.length; j++) {
                int bestBattery = sorted[best].getBatteryAt(timestamp);
                int candidateBattery = sorted[j].getBatteryAt(timestamp);
                if (candidateBattery > bestBattery
                        || (candidateBattery == bestBattery
                            && sorted[j].getBikeId().compareTo(sorted[best].getBikeId()) < 0)) {
                    best = j;
                }
            }
            Bike temporary = sorted[i];
            sorted[i] = sorted[best];
            sorted[best] = temporary;
        }
        return sorted;
    }
}
