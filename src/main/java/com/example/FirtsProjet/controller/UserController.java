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
}
