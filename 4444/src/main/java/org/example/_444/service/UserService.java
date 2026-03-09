package org.example._444.service;

import org.example._444.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private List<User> users = new ArrayList<>();

    public void register(User user){
        users.add(user);
    }

    public boolean login(String username,String password){

        for(User u : users){
            if(u.getUsername().equals(username) &&
                    u.getPassword().equals(password)){
                return true;
            }
        }

        return false;
    }
}