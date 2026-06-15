package com.company.secrets.util;

import org.springframework.stereotype.Component;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;



@Component
public class PasswordHasher {





    // Hash password
    public  String hashPassword(String password, byte[] salt, int ITERATIONS, int KEY_LENGTH, String ALGORITHM) throws Exception {

        PBEKeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                ITERATIONS,
                KEY_LENGTH
        );

        SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
        byte[] hash = factory.generateSecret(spec).getEncoded();

        return Base64.getEncoder().encodeToString(hash);
    }

    // Verify password
    public  boolean verify(String inputPassword, String storedHash, byte[] salt,
                           int ITERATIONS, int KEY_LENGTH, String ALGORITHM
                           ) throws Exception {
        String computedHash = hashPassword(inputPassword, salt,ITERATIONS, KEY_LENGTH, ALGORITHM);
        return computedHash.equals(storedHash);
    }
}
