

import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private List<User> users = new ArrayList<>();
    private List<Course> courses = new ArrayList<>();

    private DataManager() {
        // Exemples d’utilisateurs
        users.add(new User("teacher1", "Alice", "1234"));
        users.add(new User("teacher2", "Bob", "1234"));
        users.add(new User("mariem", "user", "1234"));
    }

    public static DataManager getInstance() {
        if (instance == null) instance = new DataManager();
        return instance;
    }

    public List<User> getUsers() { return users; }
    public List<Course> getAllCourses() { return courses; }

    public void addCourse(Course c) { courses.add(c); }

    public User validateLogin(String username, String password) {
        return users.stream()
                .filter(u -> u.getUsername().equals(username) && u.getPassword().equals(password))
                .findFirst().orElse(null);
    }

}