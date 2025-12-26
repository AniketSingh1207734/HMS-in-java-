package hospital.service;

import hospital.model.User;
import java.util.List;

public class AuthService {

    public static User authenticate(String username, String password, List<User> users) {

        System.out.println("---- AUTH CHECK ----");
        System.out.println("Input username = [" + username + "]");
        System.out.println("Input password = [" + password + "]");

        for (User u : users) {
            System.out.println(
                "Checking user=[" + u.getUsername() + 
                "] password=[" + u.getPassword() + "]"
            );

            if (u.getUsername().equals(username)
                    && u.getPassword().equals(password)) {

                System.out.println("AUTH SUCCESS");
                return u;
            }
        }

        System.out.println("AUTH FAILED");
        return null;
    }
}
