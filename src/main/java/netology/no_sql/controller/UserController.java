package netology.no_sql.controller;

import lombok.RequiredArgsConstructor;
import netology.no_sql.model.User;
import netology.no_sql.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    @GetMapping("/getUsers")
    public List<User> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("/getName")
    public User getUser(@RequestParam String name) {
        return userService.getUserName(name);
    }

    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PutMapping("/updateUser")
    public User updateUser(@RequestParam String name, int age) {
        userService.getUserName(name);
        userService.updateUser(name, age);
        return userService.getUserName(name);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        ResponseEntity<String> userDelete = ResponseEntity.ok(userService.getUser(id) + "DELETED");
        userService.deleteUser(id);
        return userDelete;
    }
}
