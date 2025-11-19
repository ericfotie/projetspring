package com.example.FirtsProjet.service.ServiceImpl;

import com.example.FirtsProjet.model.UserModel;
import com.example.FirtsProjet.repository.UserRepository;
import com.example.FirtsProjet.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserModel SaveUser(UserModel userModel) {
        return this.userRepository.save(userModel);
    }

    @Override
    public List<UserModel> getUser() {
        return this.userRepository.findAll();
    }

    @Override
    public UserModel updateUser(int id, UserModel userModel) {
        Optional<UserModel> optionalUser = userRepository.findById(id);

        if (!optionalUser.isPresent()) {
            return null;
        }
        UserModel existingUser = optionalUser.get();

        existingUser.setName(userModel.getName());
        existingUser.setPrenom(userModel.getPrenom());
        existingUser.setEmail(userModel.getEmail());
        existingUser.setNumber(userModel.getNumber());

        return userRepository.save(existingUser);
    }

    @Override
    public UserModel deleteUser(int id) {
        Optional<UserModel> optionalUser = userRepository.findById(id);
        if( !optionalUser.isPresent()){
            return null;
        }
        UserModel existingUser = optionalUser.get();
       userRepository.delete(existingUser);
        return existingUser;

    }

}