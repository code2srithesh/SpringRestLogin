package com.srithesh.springrestmvc.service;

import com.srithesh.springrestmvc.Model.Home;
import com.srithesh.springrestmvc.Repo.HomeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeService {

    @Autowired
    private HomeRepo homeRepo;

    public String login(Home home) {
        Home home1 = homeRepo.findByUsername(home.getUsername());
        if(home1.equals(home))
            return "Login Success";
        else
            return "login Failed";
    }

    public void addUser(Home home) {
        homeRepo.save(home);
    }
}
