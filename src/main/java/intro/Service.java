package intro;

public class Service {
    private Database database;

    public Service(Database database) {
        this.database = database;
    }

    public boolean checkAvailability() {
        System.out.println("Service : Code to check with database");
        return database.isAvailable();
    }

    public String getUserName(int userId) {
        return database.getUserName(userId);
    }

    @Override
    public String toString() {
        return "Using database with id: " + String.valueOf(database.getUniqueId());
    }
}
