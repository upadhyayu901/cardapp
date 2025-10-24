package com.neurocom.cardapp.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;
import java.security.SecureRandom;

@Service
public class CryptoService {
    private static final String AES_ALGORITHM = "AES/GCM/NoPadding";
    private static final int GCM_TAG_LENGTH = 128;
    private static final int IV_LENGTH = 12;
    private final SecretKeySpec secretKey;

    public CryptoService(@Value("${app.crypto.key}")String key){

        byte[] keyBytes = key.getBytes();
        if(keyBytes.length<16){
            throw new IllegalArgumentException("AES key must be at least 16 bytes");
        }
        this.secretKey = new SecretKeySpec(keyBytes, 0, 16, "AES");
    }
    //Encrypting plain text using AES GCM and returning Base64 encoded result
    public String encrypt(String plainText){
        try {
            byte[] iv = new byte[IV_LENGTH];
            new SecureRandom().nextBytes(iv);

            Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
            GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, parameterSpec);

            byte[] encryptedBytes = cipher.doFinal(plainText.getBytes());
            byte[] encryptedWithIv = new byte[IV_LENGTH + encryptedBytes.length];
            System.arraycopy(iv, 0, encryptedWithIv, 0, IV_LENGTH);
            System.arraycopy(encryptedBytes, 0, encryptedWithIv, IV_LENGTH, encryptedBytes.length);

            return Base64.getEncoder().encodeToString(encryptedWithIv);


        } catch (Exception e){
           throw new RuntimeException("Encryption Failed", e);
        }
    }

    public String decrypt(String cipherText){
        try {
          byte[] decoded = Base64.getDecoder().decode(cipherText);
          byte[] iv = new byte[IV_LENGTH];
          System.arraycopy(decoded, 0, iv, 0, IV_LENGTH);

          Cipher cipher = Cipher.getInstance(AES_ALGORITHM);
          GCMParameterSpec parameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
          cipher.init(Cipher.DECRYPT_MODE, secretKey, parameterSpec);

          byte[] encryptedBytes = new byte[decoded.length-IV_LENGTH];
          System.arraycopy(decoded, IV_LENGTH, encryptedBytes, 0, encryptedBytes.length);

          byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
          return new String(decryptedBytes);
        } catch (Exception e){
            throw new RuntimeException("Decryption failed", e);
        }
    }
}
