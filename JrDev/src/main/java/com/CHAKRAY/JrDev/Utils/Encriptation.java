package com.CHAKRAY.JrDev.Utils;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Base64;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Encriptation {

    
    public final String Algorithm = "AES/ECB/PKCS5Padding";
    
    
    @Value("${app.encription.key:Jhsik4561qaqd4a15dguej8uk687sv15}")
    private String SecretKey = "Jhsik4561qaqd4a15dguej8uk687sv15";

    // Building the SecretKey
    public SecretKeySpec GetSecretKey() {
        try {
            byte[] key = SecretKey.getBytes(StandardCharsets.UTF_8);
            key = Arrays.copyOf(key, 32);
            return new SecretKeySpec(key, "AES");
        } catch (Exception e) {
            throw new RuntimeException("Error creating secret key", e);
        }
    }

    // Method to encrypt data 
    public String Encrypt(String Data) throws Exception {
        try {
            
            if (Data == null) {
                throw new IllegalArgumentException("Data to encrypt cannot be null");
            }
            
            Cipher cipher = Cipher.getInstance(Algorithm);
            cipher.init(Cipher.ENCRYPT_MODE, GetSecretKey());
            byte[] EncryptedBytes = cipher.doFinal(Data.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(EncryptedBytes);
        } catch (Exception exception) {
            throw new Exception("Unexpected Error during encrypting Password: " + exception.getMessage(), exception);
        }
    }
    
    // Method to decrypt data
    public String Decrypt(String EncryptedData) throws Exception {
        try {
            
            if (EncryptedData == null || EncryptedData.trim().isEmpty()) {
                throw new IllegalArgumentException("Encrypted data cannot be null or empty");
            }
            
            Cipher cipher = Cipher.getInstance(Algorithm);
            cipher.init(Cipher.DECRYPT_MODE, GetSecretKey());
            byte[] decodedBytes = Base64.getDecoder().decode(EncryptedData);
            byte[] decryptedBytes = cipher.doFinal(decodedBytes);
            return new String(decryptedBytes, StandardCharsets.UTF_8);						
        } catch (Exception exception) {
            throw new Exception("Unexpected Error during decrypting password: " + exception.getMessage(), exception);
        }
    }
}