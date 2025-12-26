package hospital.service;

import hospital.model.User;
import hospital.util.UserFactory;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class UserService {

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();

        InputStream is = UserService.class.getResourceAsStream("/users.txt");

        if (is == null) {
            System.err.println("ERROR: users.txt not found on classpath");
            return users;
        }

        try (Scanner sc = new Scanner(is)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                if (!line.isBlank()) {
                    users.add(UserFactory.create(line.split(",")));
                }
            }
        }

        return users;
    }
}
