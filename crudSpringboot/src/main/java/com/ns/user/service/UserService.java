package com.ns.user.service;

import com.ns.user.entity.User;
import com.ns.user.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser (User userReq){
        User userResp = userRepository.save(userReq);
        return userResp;
    }

    public User getUser (Long id){
        Optional<User> userResp = userRepository.findById(id);

        if(userResp.isPresent()) {
            return  userResp.get();
        }
        return null;
    }

    public List<User> getAllUser(){
        List<User> userList = userRepository.findAll();
        return userList;
    }

    public User updateUser(Long id ,User userReq) {
        Optional<User> existingUser = userRepository.findById(id);

        if (existingUser.isEmpty()) {
            return null;
        }

        User userToSave = existingUser.get();
        userToSave.setName(userReq.getName());
        userToSave.setCity(userReq.getCity());
        userToSave.setEmail(userReq.getEmail());
        userToSave.setPassword(userReq.getPassword());

       return userRepository.save(userToSave);
    }

    public Boolean deleteUser(Long id){
        Boolean isUser = userRepository.existsById(id);

        if(!isUser) return false;

        userRepository.deleteById(id);
        return true;
    }
}
