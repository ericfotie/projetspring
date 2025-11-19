package com.example.FirtsProjet.repository;

import com.example.FirtsProjet.model.UserModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository  extends JpaRepository<UserModel,Integer> {
}
