package com.Palindrome.PalindromeCheck.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Palindrome.PalindromeCheck.DTOs.UserRequest;
import com.Palindrome.PalindromeCheck.DTOs.UserResponse;
import com.Palindrome.PalindromeCheck.services.PalindromService;

@RestController
@RequestMapping("/api")
public class PalindromeController {

    @Autowired
    private PalindromService palindromService;

    @PostMapping("/check/palindrome")
    public ResponseEntity<UserResponse> palindrome(@RequestBody UserRequest userRequest) {
        UserResponse res = palindromService.checkPalindrom(userRequest);
        return ResponseEntity.ok(res);
    }

}
