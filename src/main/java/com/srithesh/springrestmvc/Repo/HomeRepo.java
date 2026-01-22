package com.srithesh.springrestmvc.Repo;

import com.srithesh.springrestmvc.Model.Home;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface HomeRepo extends JpaRepository<Home,Integer> {

    Optional<Home> findByUsernameAndPassword(String username, String password);
}
