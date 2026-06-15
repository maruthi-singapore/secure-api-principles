package com.company.secrets.services;

import com.company.api.PwdRequest;
import com.company.secrets.repos.User;
import com.company.secrets.repos.UserRepo;
import com.company.secrets.util.PasswordHasher;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;

@AllArgsConstructor
@Service
public class SecureServiceImpl implements SecureService {

    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 100000; // can be tuned
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    private final PasswordHasher passwordHasher;
    private final UserRepo userRepo;

    @Override
    public String save(PwdRequest pwdRequest) {
       String salt = Base64.getEncoder().encodeToString(this.generateSalt());
        try {
            String hashing = passwordHasher.hashPassword(pwdRequest.getInputPassword(),this.generateSalt(),ITERATIONS,KEY_LENGTH,ALGORITHM);
            User user = new User(pwdRequest.getId(),hashing,salt,ALGORITHM,ITERATIONS,"v1");
            userRepo.save(user);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return "";
    }

    @Override
    public boolean verifyPassword(Long id, String inputPassword) {
        return false;
    }

    // Generate random salt
    private  byte[] generateSalt() {
        byte[] salt = new byte[SALT_LENGTH];
        new SecureRandom().nextBytes(salt);
        return salt;
    }
}
