public class DatabaseManager {

    /*
    1
    private static instance of the class. It has initialized to null
    it will be created only when needed
     */
    private static DatabaseManager instance;

    // a sample variable to show that the instance is the same
    public String connectionString = "";

    // 2
    // the private constructor to prevent instantiation from outside.
    private DatabaseManager() {
        // Simulate a slow connection setup.
        try {
            Thread.sleep(10000);
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }
        System.out.println("DatabaseManager instance created.");
    }

    // 3
    // the public static method to get the single instance of the class.
    public static DatabaseManager getInstance() {
        // LAZY initialization: create the instance only if it doesn't exist.
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    // sample business method.
    public void executeQuery(String query) {
        System.out.println("Executing query '" + query + "' on connection: " + connectionString);
    }

}
