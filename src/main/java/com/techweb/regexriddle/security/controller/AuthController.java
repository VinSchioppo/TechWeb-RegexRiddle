package com.techweb.regexriddle.security.controller;

import com.techweb.regexriddle.dto.player.PlayerUserInfoDto;
import com.techweb.regexriddle.security.model.AuthRequest;
import com.techweb.regexriddle.security.model.AuthResponse;
import com.techweb.regexriddle.security.service.auth.AuthService;
import com.techweb.regexriddle.service.player.PlayerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController
{

    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    private final AuthService authService;

    private final PlayerService playerService;

    @Autowired
    AuthController(
            final AuthService authService,
            final PlayerService playerService)
    {
        this.authService = authService;
        this.playerService = playerService;
    }

    @PostMapping(value = "/signup")
    public ResponseEntity<PlayerUserInfoDto> signUp(
            @RequestBody PlayerUserInfoDto player)
    {
        logger.info("****** Registriamo un nuovo utente *******");

        playerService.insertPlayer(player);

        logger.info("Utente registrato con successo.");

        return new ResponseEntity<>(new HttpHeaders(), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest authRequest)
    {
        logger.info("****** Verifichiamo le informazioni di login *******");

        return authService.authenticate(authRequest);
    }
}
