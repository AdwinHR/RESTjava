package com.Rest.RestAPI;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/users")  
public class RestClass {

    private List<Map<String, String>> users = new ArrayList<>();

    public RestClass() {
        Map<String, String> user = new HashMap<>();
        user.put("id", "1");
        user.put("name", "Adwin");
        user.put("age", "23");
        users.add(user);
         Map<String, String> user2 = new HashMap<>();
        user2.put("id", "2");
        user2.put("name", "Lav");
        user2.put("age", "25");
        users.add(user2);
    }

    // GET all users
    @GetMapping("/")
    public List<Map<String, String>> getAll() {
        return users;
    }

    // POST create a new user
    @PostMapping("/")
    public Map<String, String> create(@RequestBody Map<String, String> user) {
        users.add(user);
        return user;
    }

    // GET by ID
    @GetMapping("/{id}")
    public Map<String, String> getById(@PathVariable String id) {
        return users.stream()
                .filter(u -> u.get("id").equals(id))
                .findFirst()
                .orElse(Map.of("error", "User not found"));
    }

    // PUT update
    @PutMapping("/{id}")
    public Map<String, String> update(@PathVariable String id, @RequestBody Map<String, String> user) {
        for (Map<String, String> u : users) {
            if (u.get("id").equals(id)) {
                u.putAll(user);
                return u;
            }
        }
        return Map.of("error", "User not found");
    }

    // DELETE
    @DeleteMapping("/{id}")
    public Map<String, String> delete(@PathVariable String id) {
        boolean removed = users.removeIf(u -> u.get("id").equals(id));
        return Map.of("status", removed ? "Deleted" : "User not found");
    }
}
