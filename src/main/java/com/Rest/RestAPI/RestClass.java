package com.Rest.RestAPI;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class RestClass {

    // List of users, each user is a Map<String, String>
    private List<Map<String, String>> users = new ArrayList<>();

    public RestClass() {
        // Initial user
        Map<String, String> user1 = new HashMap<>();
        user1.put("id", "1");
        user1.put("name", "Adwin");
        user1.put("age", "25");
        users.add(user1);

        Map<String, String> user2 = new HashMap<>();
        user2.put("id", "2");
        user2.put("name", "Lav");
        user2.put("age", "25");
        users.add(user2);
    }

    // GET all users
    @GetMapping("/")
    public List<Map<String, String>> getAllUsers() {
        return users;
    }

    // GET user by id
    @GetMapping("/{id}")
    public Map<String, String> getUserById(@PathVariable String id) {
        for (Map<String, String> user : users) {
            if (user.get("id").equals(id)) {
                return user;
            }
        }
        return Map.of("error", "User not found");
    }

    // CREATE new user
    @PostMapping("/")
    public Map<String, String> createUser(@RequestBody Map<String, String> newUser) {
        users.add(newUser);
        return newUser;
    }

    // UPDATE user by id
    @PutMapping("/{id}")
    public Map<String, String> updateUser(@PathVariable String id, @RequestBody Map<String, String> updatedUser) {
        for (Map<String, String> user : users) {
            if (user.get("id").equals(id)) {
                user.putAll(updatedUser); // Update fields
                return user;
            }
        }
        return Map.of("error", "User not found");
    }

    // DELETE user by id
    @DeleteMapping("/{id}")
    public Map<String, String> deleteUser(@PathVariable String id) {
        for (Map<String, String> user : users) {
            if (user.get("id").equals(id)) {
                users.remove(user);
                return Map.of("message", "User deleted");
            }
        }
        return Map.of("error", "User not found");
    }
}
