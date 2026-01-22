package dev.xin.pracnullpointerexception.users;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    // initialize service
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/find-email")
    public User findUserByEmail(@RequestParam String email){
        User user = userService.findByEmail(email);

        if(user.firstName().equalsIgnoreCase("rr")){
            System.out.println("Im able to find RR");
        }

        return user;
    }
}
