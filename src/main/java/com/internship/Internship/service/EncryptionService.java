package com.internship.Internship.service;

import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Service
public class EncryptionService {

    private static final String KEY = "1233210012332100";

    public String encrypt(String data){
        try{
            SecretKeySpec secretKey = new SecretKeySpec(KEY.getBytes(), "AES");
            Cipher cip = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cip.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cip.doFinal(data.getBytes());
            return Base64.getEncoder().encodeToString(encrypted);
        }catch (Exception e){
            throw new RuntimeException("Error while encrypted: "+ e);
        }
    }
    public String decrypt(String encryptedData){
        try{
            SecretKeySpec secretKey = new SecretKeySpec(KEY.getBytes(), "AES");
            Cipher cip = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cip.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decoded = Base64.getDecoder().decode(encryptedData);
            return new String(cip.doFinal(decoded));
        }catch (Exception e){
            throw new RuntimeException("Error while decrypting "+ e);
        }
    }
}
