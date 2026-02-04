package com.example.demoproject.Repositories;

import com.example.demoproject.Model.UserDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository <UserDTO,Integer>{
}
