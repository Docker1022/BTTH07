package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {  // Implement cho Spring Security
    
    @Autowired
    private UserRepository userRepository;
    
    // Đăng ký user mới (thêm vào DB)
    public User registerUser(User user) {
        // Kiểm tra username tồn tại
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username đã tồn tại!");
        }
        return userRepository.save(user);  // Lưu với password thô
    }
    
    // Load user cho Security (UserDetailsService)
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User không tồn tại: " + username));
        
        // Trả về UserDetails với password thô (không encode)
        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())  // Password thô
                .roles("USER")  // Role mặc định USER (có thể thêm ROLE_ADMIN nếu cần)
                .build();
    }
    
    // Lấy user theo username (cho controller)
    public User getUserByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
}