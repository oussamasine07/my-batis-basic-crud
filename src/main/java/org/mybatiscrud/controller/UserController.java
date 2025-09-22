package org.mybatiscrud.controller;

import org.mybatiscrud.model.User;
import org.mybatiscrud.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService userService;

    public UserController (
            final UserService userService
    ) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> findAll () {
        return userService.findAll();
    };

    @GetMapping("/{id}")
    public User findById (@PathVariable Long id ) {
        return userService.findById( id );
    }

    @PostMapping
    public void insert ( @RequestBody User user ) {
        userService.insert( user );
    };

    @PutMapping("/{id}")
    public void update ( @PathVariable Long id, @RequestBody User user ) {
        user.setId( id );
        userService.update( user );
    };

    @DeleteMapping("/{id}")
    public void delete ( @PathVariable Long id ) {
        userService.delete( id );
    };

}
