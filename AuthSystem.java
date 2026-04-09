import java.util.*;

class AuthSystem {
    HashMap<String, User> users = new HashMap<>();

    boolean register(String u, String p) {
        if (users.containsKey(u)) {
            System.out.println("User exists!");
            return false;
        }
        users.put(u, new User(u, p));
        System.out.println("Registered!");
        return true;
    }

    User login(String u, String p) {
        if (users.containsKey(u) &&
            users.get(u).password.equals(p)) {
            System.out.println("Login success!");
            return users.get(u);
        }
        System.out.println("Invalid login!");
        return null;
    }
}