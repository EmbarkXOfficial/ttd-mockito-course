package exceptions;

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
        if (userId == 0)
            return "";
        return database.getUserNameFromDatabase(userId);
    }

    public void updateUser(int userId, int age) throws DatabaseException {
        if (userId == 0)
            return;
        else {
            User user = null;
            try {
                user = database.getUser(userId);
            } catch (DatabaseException throwables) {
                throw new DatabaseException("Error while updating user : " + throwables.getMessage());
            }
            /*if(user.getAge() == age)
                return;*/
            user.setAge(age);
            database.saveUser(user);
        }

    }

    public void addUser(User user) throws DatabaseException {
        database.saveUser(user);
    }

    @Override
    public String toString() {
        return "Using database with id: " + String.valueOf(database.getUniqueId());
    }
}
