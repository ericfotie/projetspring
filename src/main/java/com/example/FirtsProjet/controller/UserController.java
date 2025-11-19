package com.example.FirtsProjet.controller;

import com.example.FirtsProjet.model.UserModel;
import com.example.FirtsProjet.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/save")
    public ResponseEntity<UserModel> SaveUser(@RequestBody UserModel userModel){
        return ResponseEntity.status(HttpStatus.CREATED).body(this.userService.SaveUser(userModel));
    }
    @GetMapping("/all")
    public ResponseEntity<List<UserModel>> getAllUsers(){
        return ResponseEntity.status(HttpStatus.OK).body(this.userService.getUser());
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserModel> updateUser(@PathVariable("id") int id, @RequestBody UserModel userModel) {
        UserModel updatedUser = userService.updateUser(id, userModel);
        if (updatedUser == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(this.userService.SaveUser(updatedUser));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<UserModel> deleteUser(@PathVariable int id) {
        UserModel deletedUser = userService.deleteUser(id);

        if (deletedUser == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deletedUser);
    }


}