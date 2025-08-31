package tn.esprit.examen.nomPrenomClasseExamen.controllers;


import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.examen.nomPrenomClasseExamen.entities.User;
import tn.esprit.examen.nomPrenomClasseExamen.services.IServices;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserRestController {
    private final IServices services;

    // Add a new user
    @PostMapping("addUser/add")
    public User addUser(@RequestBody User user) {
        return services.addUser(user);
    }

    // Get all users
    @GetMapping("getAllUsers/all")
    public List<User> getAllUsers() {
        return services.getAllUsers();
    }

    // Get user by ID
    @GetMapping("getUserById/{id}")
    public User getUserById(@PathVariable Long id) {
        return services.getUserById(id);
    }

    // Update user
    @PutMapping("updateUser/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return services.updateUser(id, user);
    }

    // Delete user
    @DeleteMapping("deleteUser/{id}")
    public void deleteUser(@PathVariable Long id) {
        services.deleteUser(id);
    }
}
