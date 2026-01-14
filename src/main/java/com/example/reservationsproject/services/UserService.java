package com.example.reservationsproject.services;

import com.example.reservationsproject.entities.User;
import com.example.reservationsproject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
   public void createUser(User user) {
       userRepository.save(user);
   }
   public List<User> getAllUsers() {
       return userRepository.findAll();
   }
   public void deleteUser(User user) {
       userRepository.delete(user);
   }
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
   public User getUserByEmail(String email) {
       return userRepository.findByEmail(email);

   }
}
