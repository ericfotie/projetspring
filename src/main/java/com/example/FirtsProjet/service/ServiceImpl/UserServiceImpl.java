package com.example.FirtsProjet.service.ServiceImpl;

import com.example.FirtsProjet.model.UserModel;
import com.example.FirtsProjet.repository.UserRepository;
import com.example.FirtsProjet.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
