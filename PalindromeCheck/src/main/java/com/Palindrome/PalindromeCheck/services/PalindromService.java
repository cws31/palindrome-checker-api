package com.Palindrome.PalindromeCheck.services;

import org.springframework.stereotype.Service;

import com.Palindrome.PalindromeCheck.DTOs.UserRequest;
import com.Palindrome.PalindromeCheck.DTOs.UserResponse;

@Service
public class PalindromService {

    public UserResponse checkPalindrom(UserRequest userRequest) {
        String input = userRequest.getInputString();
        String reversed = new StringBuilder(input).reverse().toString();
        UserResponse response = new UserResponse();
        if (input.equals(reversed)) {
            response.setOutput("Yes, This is Palindrom");
        } else {
            response.setOutput("No, This is not a Palindrom");
        }

        return response;
    }

}
