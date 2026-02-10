package com.internship.Internship.controller;

import com.internship.Internship.service.EncryptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EncryptionController {

    @Autowired
    private EncryptionService encryptionService;

    @PostMapping("/encrypting")
    public Map<String, Object> encryptData(@RequestParam String user, @RequestParam String password){
        Map<String, Object> response = new HashMap<>();
        String combine = user +":"+ password;
        String encryptedData = encryptionService.encrypt(combine);
        response.put("successResponse ", 0);
        response.put("EncryptedData ", encryptedData);
        return response;
    }
    @PostMapping("/decrypting")
    public Map<String, Object> decryptData(@RequestParam String encryptedData){
        Map<String, Object> response = new HashMap<>();
        String decrypted = encryptionService.decrypt(encryptedData);
        String[] parts = decrypted.split(":");
        response.put("successResponse", 0);
        response.put("DecryptedName", parts[0]);
        response.put("DecryptedPassword", parts[1]);
        return response;
    }
}
