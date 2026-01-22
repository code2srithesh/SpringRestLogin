package com.srithesh.springrestmvc.Repo;

import com.srithesh.springrestmvc.Model.Home;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeRepo extends JpaRepository<Home,Integer> {

    Home findByUsername(String username);

}
