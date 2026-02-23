package spy;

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

    public User getUser(int userId) {
        // code to get user from database
        return new User(1, "test", 33);
    }

    public boolean saveUser(User user) {
        // code to save in database
        return true;
    }

    public String getUserName(String firstName, String lastName){
        // code to find user name from database
        return "test user name";
    }

    public int getUserAge(int id){
        // code to find age from database
        return 100;
    }

}
