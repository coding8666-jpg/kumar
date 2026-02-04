package com.example.demoproject.Services;

import com.example.demoproject.Model.UserDTO;
import com.example.demoproject.Repositories.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
     UserRepo userRepo;
    @Autowired
    public UserServiceImp(UserRepo userRepo){
        this.userRepo = userRepo;
    }
    @Override
    public UserDTO insert(UserDTO userDTO){
        System.out.println(toString());
        return this.userRepo.save(userDTO);
    }
}
