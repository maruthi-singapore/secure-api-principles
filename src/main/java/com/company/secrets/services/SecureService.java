package com.company.secrets.services;

import com.company.api.PwdRequest;

public interface SecureService {

    public String save(PwdRequest pwdRequest);
    public boolean verifyPassword(Long id, String inputPassword);
}
