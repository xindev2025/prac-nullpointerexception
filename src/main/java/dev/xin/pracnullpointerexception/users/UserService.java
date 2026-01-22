package dev.xin.pracnullpointerexception.users;

import jakarta.annotation.Nullable;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final List<User> users = new ArrayList<>();


    @Nullable public User findByEmail(String email){
        users.add(new User(1, "rr", "xin", "rr"));
        return users.stream().filter(u -> u.email().equalsIgnoreCase(email)).findFirst().orElse(null);
    }
}
