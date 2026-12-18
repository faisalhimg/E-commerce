package org.vc.perfumestoreproject.controller.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.vc.perfumestoreproject.entity.User;
import org.vc.perfumestoreproject.service.UserService;

import java.util.List;

@RestController()
@RequestMapping("/api")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    //GET: all users
    @GetMapping("/users")
    public List<User> getAllUsers(){
        return userService.getAllUsers();
    }

    //GET: Single user

    @GetMapping("/users/{id}")
    public User getUser(@PathVariable Long id){
        return userService.getUserById(id);
    }

    //POST: add user
    @PostMapping("/users")
    public List<User> addUser(@RequestBody User newUser){
        userService.addUser(newUser);
        return userService.getAllUsers();
    }

    //DELETE: remove user
    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        userService.deleteUser(id);
        return ResponseEntity.noContent().build(); //204
    }

    //UPDATE: user info
    @PutMapping("/users/{id}")
    public ResponseEntity<User> updateUser(
            @PathVariable Long id,
            @RequestBody User updateUser )
    {
        User user = userService.updateUser(id, updateUser);
        return ResponseEntity.ok(user); //200
    }




}
