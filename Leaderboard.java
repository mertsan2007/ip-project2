public class Leaderboard {
    /**
     * Constants
     */
    private static final String NO_TRIPS_MSG = "No trips registered.\n";
    private static final String TOP_USER_MSG = "%s, %d, %d minutes.\n";

    public static void showTopUsers(User[] users) {
        if (users.length == 0) {
            System.out.printf(NO_TRIPS_MSG);
            return;
        }

        int maxTrips = getMaxCompletedTrips(users);
        if (maxTrips == 0)
            System.out.printf(NO_TRIPS_MSG);
        else {
            User[] topUsers = collectTopUsers(users, maxTrips);
            sort(topUsers);
            printTopUsers(topUsers);
        }
    }

    private static int getMaxCompletedTrips(User[] users) {
        int max = 0;
        for (int i = 0; i < users.length; i++) {
            if (users[i].getCompletedTrips() > max) {
                max = users[i].getCompletedTrips();
            }
        }
        return max;
    }

    private static User[] collectTopUsers(User[] users, int maxTrips) {
        User[] topUsers = new User[users.length];
        int count = 0;
        for (int i = 0; i < users.length; i++) {
            if (users[i].getCompletedTrips() == maxTrips) {
                topUsers[count] = users[i];
                count++;
            }
        }
        return resize(topUsers, count);
    }

    private static User[] resize(User[] users, int count) {
        User[] resized = new User[count];
        for (int i = 0; i < count; i++) {
            resized[i] = users[i];
        }
        return resized;
    }

    private static void sort(User[] users) {
        for (int i = 0; i < users.length - 1; i++) {
            int best = i;
            for (int j = i + 1; j < users.length; j++) {
                if (shouldComeBefore(users[j], users[best])) {
                    best = j;
                }
            }
            User temporary = users[i];
            users[i] = users[best];
            users[best] = temporary;
        }
    }

    private static boolean shouldComeBefore(User candidate, User currentBest) {
        if (candidate.getTotalTripMinutes() != currentBest.getTotalTripMinutes()) {
            return candidate.getTotalTripMinutes() > currentBest.getTotalTripMinutes();
        }
        return candidate.getName().compareTo(currentBest.getName()) < 0;
    }

    private static void printTopUsers(User[] users) {
        for (int i = 0; i < users.length; i++) {
            User user = users[i];
            System.out.printf(TOP_USER_MSG, user.getName(), user.getCompletedTrips(),
                    user.getTotalTripMinutes());
        }
    }
}
