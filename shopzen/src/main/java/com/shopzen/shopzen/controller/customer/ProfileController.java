package com.shopzen.shopzen.controller.customer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.shopzen.shopzen.dto.UserProfileDto;
import com.shopzen.shopzen.entity.User;
import com.shopzen.shopzen.repository.UserRepository;


@RestController
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class ProfileController {

    @Autowired
    private UserRepository userRepository;

    // GET PROFILE
    @GetMapping("/profile/{userId}")
    public ResponseEntity<UserProfileDto> getProfile(@PathVariable long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return ResponseEntity.ok(user.getDto());
    }

    // UPDATE PROFILE
    @PostMapping("/profile/update")
    public ResponseEntity<UserProfileDto> updateProfile(@RequestBody UserProfileDto dto) {
        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        if (dto.getImg() != null) {
            user.setImg(dto.getImg());
        }

        userRepository.save(user);
        return ResponseEntity.ok(user.getDto());
    }

    // UPLOAD IMAGE
    @PostMapping("/profile/upload/{id}")
    public ResponseEntity<String> uploadImage(@PathVariable long id,
                                              @RequestParam("file") MultipartFile file) {
        try {
            User user = userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            user.setImg(file.getBytes());
            userRepository.save(user);
            return ResponseEntity.ok("Image uploaded successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Upload failed");
        }
    }
    
    @GetMapping("/profile/by-username/{username}")
    public ResponseEntity<UserProfileDto> getProfileByUsername(@PathVariable String username) {

        User user = userRepository.findByName(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfileDto dto = new UserProfileDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setImg(user.getImg());

        return ResponseEntity.ok(dto);
    }
}
