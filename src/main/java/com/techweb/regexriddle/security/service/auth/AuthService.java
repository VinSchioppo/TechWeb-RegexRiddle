package com.techweb.regexriddle.security.service.auth;


import com.techweb.regexriddle.security.model.AuthRequest;
import com.techweb.regexriddle.security.model.AuthResponse;

public interface AuthService
{
    AuthResponse authenticate(AuthRequest authRequest);
}
