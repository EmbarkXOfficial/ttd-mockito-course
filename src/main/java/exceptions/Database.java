package exceptions;

public class Database {
    public boolean isAvailable() {
        // code to check with database
        System.out.println("Database : Code to check with database");
        return false;
    }

    public String getUserNameFromDatabase(int id) {
        // code to check with database
        return "Demo name";
    }

    public int getUniqueId() {
        // code to check with database
        return 42;
    }

    public User getUser(int userId) throws DatabaseException {
        // code to get user from database
        return new User(1, "test", 33);
    }

    public void saveUser(User user) throws DatabaseException {
        // code to save in database
        System.out.println("User saved");
    }
}
