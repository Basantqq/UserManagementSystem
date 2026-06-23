package com.example.UserManagementSystem.Service;

import com.example.UserManagementSystem.DTO.UserDTO;
import com.example.UserManagementSystem.Entity.User;
import com.example.UserManagementSystem.Repository.UserRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public UserDTO getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("User not found with id: "));

        return convertToUserDTO(user);
    }

    public  UserDTO getUserByUsername (String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() ->
                new RuntimeException("User not found with id: "));
    return convertToUserDTO(user);

}
public List<UserDTO> getAllUsers(){
        List<User> listOfUsers= userRepository.findAll();
        return listOfUsers.stream()
                .map(this::convertToUserDTO)
                .collect(Collectors.toList());
    }








    private UserDTO convertToUserDTO(User user) {

        UserDTO userDTO = new UserDTO();

        userDTO.setId(user.getId());
        userDTO.setUsername(user.getUsername());
        userDTO.setEmail(user.getEmail());

        return userDTO;
    }

    public @Nullable UserDTO getUserByUsername(String username) {
        return null;
    }

    public Object getAllUsers() {
    }
}