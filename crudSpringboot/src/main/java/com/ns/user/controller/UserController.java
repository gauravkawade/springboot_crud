package com.ns.user.controller;

import com.ns.user.entity.User;
import com.ns.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService=userService;
    }

    //create user
    @PostMapping("/create")
    public ResponseEntity<User> createUser(@RequestBody User user){
        User createdUsers = userService.createUser(user);

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(createdUsers);

    }

    //read one user
    @GetMapping("/get/{id}")
    public  ResponseEntity<User> getUser(@PathVariable Long id) {
        User userResp = userService.getUser(id);

        if(userResp == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userResp);
    }

    //to get all user
    @GetMapping("/getAll")
    public  ResponseEntity<List<User>> getAllUser() {
        List<User> userList = userService.getAllUser();

        if(userList.isEmpty()){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userList);
    }

    //update user
    @PutMapping ("/update/{id}")
    public  ResponseEntity<User> updateUser(@PathVariable Long id,
                                            @RequestBody User userReq) {

        User userResp = userService.updateUser(id ,userReq);

        if(userResp == null){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(userResp);
    }


    //delete User

    @DeleteMapping("/delete/{id}")
    public ResponseEntity <String> deleteUser(@PathVariable Long id){
       Boolean isDeleted = userService.deleteUser(id);

       if(!isDeleted) {
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok("Record deleted " );
    }
}

