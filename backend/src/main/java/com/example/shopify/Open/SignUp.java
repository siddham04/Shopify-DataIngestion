package com.example.shopify.Open;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopify.model.User;
import com.example.shopify.service.UserService;

@RestController
@RequestMapping("/open")
public class SignUp {

    @Autowired
    private UserService userService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        try {
            User created = userService.registerUser(
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getCountry(),
                user.getStoreUrl()  // storeUrl instead of location
            );
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("User registered with ID: " + created.getId());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
}
