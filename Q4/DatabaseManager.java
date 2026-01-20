public class DatabaseManager {
  private static DatabaseManager instance;

  private DatabaseManager() {
    System.out.println("Initialising Database Connection...");
  }

  public static DatabaseManager getInstance() {
    if (instance == null) {
      instance = new DatabaseManager();
    }
    return instance;
  }

  public void runQuery(String query) {
    System.out.println("Running: " + query);
  }
}
