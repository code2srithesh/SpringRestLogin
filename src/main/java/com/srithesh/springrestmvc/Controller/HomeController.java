package com.srithesh.springrestmvc.Controller;

import com.srithesh.springrestmvc.Model.Home;
import com.srithesh.springrestmvc.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
public class HomeController {

    @Autowired
    private HomeService homeService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Home home) {
        try {
            String result = homeService.login(home);
            return new ResponseEntity<>(result, HttpStatus.OK);
        }catch(Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.UNAUTHORIZED);
        }
    }

    @PostMapping(value = "/adduser", consumes = "application/json")
    public ResponseEntity<String> adduser(@RequestBody Home home) {
        try {
            homeService.addUser(home);
            return new ResponseEntity<>("User added successfully", HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
