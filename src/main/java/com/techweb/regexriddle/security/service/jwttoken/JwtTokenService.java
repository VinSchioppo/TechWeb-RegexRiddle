package com.techweb.regexriddle.security.service.jwttoken;

import org.springframework.security.core.Authentication;

public interface JwtTokenService
{
    String generateToken(Authentication authentication);
    Long extractExpirationTime(String token);
}
