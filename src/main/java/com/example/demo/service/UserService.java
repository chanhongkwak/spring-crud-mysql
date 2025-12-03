package com.example.demo.service;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.dto.UserResponseDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // 전체 조회
    public List<UserResponseDTO> getUsers() {
        List<User> users = userRepository.findAll();
        List<UserResponseDTO> result = new ArrayList<>();

        for (User user : users) {
            result.add(new UserResponseDTO(user.getId(), user.getName()));
        }

        return result;
    }

    // 한 명 조회 (예외 처리 적용)
    public UserResponseDTO getUser(Long id) {
        return userRepository.findById(id)
                .map(user -> new UserResponseDTO(user.getId(), user.getName()))
                .orElseThrow(() -> new UserNotFoundException(id));
    }

    // 추가
    public UserResponseDTO addUser(UserRequestDTO requestDTO) {
        User user = new User();
        user.setName(requestDTO.getName());
        User savedUser = userRepository.save(user);

        return new UserResponseDTO(savedUser.getId(), savedUser.getName());
    }

    // 수정 (DB에 없는 id라면 예외)
    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));

        user.setName(requestDTO.getName());
        User savedUser = userRepository.save(user);

        return new UserResponseDTO(savedUser.getId(), savedUser.getName());
    }

    // 삭제 (존재 확인 후 삭제)
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException(id);
        }
        userRepository.deleteById(id);
    }
}
