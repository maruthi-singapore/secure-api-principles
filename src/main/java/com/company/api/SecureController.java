package com.company.api;

import com.company.secrets.services.SecureService;
import lombok.AllArgsConstructor;
import org.hibernate.annotations.NotFound;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/secrets")
public class SecureController {

    private final SecureService secureService;

    @PostMapping
    public void saveSecrets(@RequestBody  PwdRequest pwdRequest) {
        secureService.save(pwdRequest);
    }
}
