package com.example.demo.controller;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")   // 공통 prefix: /users
public class HelloController {

    @Autowired
    private UserService userService;

    // GET /users
    @GetMapping
    public List<UserResponseDTO> getUsers() {
        return userService.getUsers();
    }

    // GET /users/{id}
    @GetMapping("/{id}")
    public UserResponseDTO getUser(@PathVariable Long id) {
        return userService.getUser(id);
    }

    // POST /users
    @PostMapping
    public UserResponseDTO addUser(@RequestBody UserRequestDTO requestDTO) {
        return userService.addUser(requestDTO);
    }

    // PUT /users/{id}
    @PutMapping("/{id}")
    public UserResponseDTO updateUser(@PathVariable Long id,
                                      @RequestBody UserRequestDTO requestDTO) {
        return userService.updateUser(id, requestDTO);
    }

    // DELETE /users/{id}
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
