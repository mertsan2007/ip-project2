public class AccountManager {
    /**
     * Constants
     */
    private final static String USER_EXIST_ERROR_MSG = "User %s already registered.\n";
    public final static String USER_CREATED_MSG = "User %s successfully registered with balance %.2f euros.\n";

    public final static String USER_NOT_FOUND_ERROR_MSG = "User %s not registered.\n";
    public final static String USER_ALREADY_RIDING_ERROR_MSG = "User %s already riding.\n";
    public final static String USER_INSUFFICIENT_BALANCE_MSG = "Insufficient balance.\n";

    private final static String INVALID_AMOUNT_ERROR_MSG = "Invalid amount %.2f euros.\n";
    private final static String USER_BALANCE_MSG = "%s has a balance of %.2f euros.\n";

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
     * Adds balance to a user.
     * pre: userName != null
     * @param userName
     * @param amount
     */
    public static void pay(String userName, int amount) {
        User user = findUser(userName);
        if (user == null)
            System.out.printf(USER_NOT_FOUND_ERROR_MSG, userName);
        else if (amount <= 0)
            System.out.printf(INVALID_AMOUNT_ERROR_MSG, Computations.convertCentsToEur(amount));
        else {
            user.addBalance(amount);
            System.out.printf(USER_BALANCE_MSG, userName, user.getBalanceEur());
        }
    }

    /**
     * Return the list of registered users
     * pre: usersList != null
     */
    public static User[] getUsers() {
        User[] result = new User[userCount];
        for (int i = 0; i < userCount; i++) {
            result[i] = usersList[i];
        }
        return result;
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
