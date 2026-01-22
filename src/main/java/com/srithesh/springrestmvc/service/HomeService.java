package com.srithesh.springrestmvc.service;

import com.srithesh.springrestmvc.Model.Home;
import com.srithesh.springrestmvc.Repo.HomeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class HomeService {

    @Autowired
    private HomeRepo homeRepo;

    public String login(Home home) {
        Optional<Home> user =
                homeRepo.findByUsernameAndPassword(
                        home.getUsername(),
                        home.getPassword()
                );

        if (user.isPresent()) {
            return "Login successful";
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }

    public void addUser(Home home) {
        homeRepo.save(home);
    }
}
