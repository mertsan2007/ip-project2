public class AccountManager {
    /**
     * Constants
     */
    private final static String USER_EXIST_ERROR_MSG = "User %s already registered.\n";
    public final static String USER_CREATED_MSG = "User %s successfully registered with balance %.2f euros.\n";

    public final static String USER_NOT_FOUND_ERROR_MSG = "User %s not registered.\n";
    public final static String USER_ALREADY_RIDING_ERROR_MSG = "User %s already riding.\n";
    public final static String USER_INSUFFICIENT_BALANCE_MSG = "Insufficient balance.\n";

    private static User[] usersList;
    private static int userCount;

    /**
     * Initialize the users list and count
     */
    public static void initUsers() {
        usersList = new User[Computations.DEFAULT_ARRAY_SIZE];
        userCount = 0;
    }

    /**
     * Registers a new user.
     * pre: newUserName != null
     * @param newUserName
     * @param newUserBalance
     */
    public static void createUser(String newUserName, int newUserBalance) {
        if (findUser(newUserName) != null) {
            System.out.printf(USER_EXIST_ERROR_MSG, newUserName);
            return;
        }

        int actualBalance = Math.max(0, newUserBalance);
        if (userCount == usersList.length) {
            growUsers();
        }
        usersList[userCount++] = new User(newUserName, actualBalance);
        System.out.printf(USER_CREATED_MSG, newUserName, Computations.convertCentsToEur(actualBalance));
    }

    /**
     * Finds a registered user by name.
     * pre: name != null
     * @param name
     */
    public static User findUser(String name) {
        for (int i = 0; i < userCount; i++) {
            if (usersList[i].getName().equals(name)) {
                return usersList[i];
            }
        }
        return null;
    }

    /**
     * Doubles the capacity of the userlist
     */
    private static void growUsers() {
        User[] grown = new User[usersList.length * Computations.ARRAY_GROWTH_FACTOR];
        for (int i = 0; i < usersList.length; i++) {
            grown[i] = usersList[i];
        }
        usersList = grown;
    }
}
