public class Main {

    // Test singleton with a client simulation

    public static void main(String[] args) {

        System.out.println("Trying to get the first instance...");
        DatabaseManager manager1 = DatabaseManager.getInstance();
        manager1.connectionString = "PostgreSQL_Connection";
        manager1.executeQuery("SELECT * FROM users");


        System.out.println("\nTrying to get the second instance...");
        DatabaseManager manager2 = DatabaseManager.getInstance();
        // Notice that the "DatabaseManager instance created." message does NOT appear again.
        // We are getting the exact same object.
        manager2.executeQuery("SELECT * FROM products");

        // Verify that both variables point to the same object in memory.
        if (manager1 == manager2) {
            System.out.println("\nmanager1 and manager2 are the SAME instance. Singleton works! 👍");
        }
    }
}