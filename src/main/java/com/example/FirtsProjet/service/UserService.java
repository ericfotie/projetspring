package com.example.FirtsProjet.service;

import com.example.FirtsProjet.model.UserModel;

import java.util.List;

public interface UserService {
    public UserModel SaveUser(UserModel userModel);
    public List<UserModel> getUser();
    public UserModel updateUser(int id ,UserModel userModel);
    public UserModel deleteUser(int id );
}
