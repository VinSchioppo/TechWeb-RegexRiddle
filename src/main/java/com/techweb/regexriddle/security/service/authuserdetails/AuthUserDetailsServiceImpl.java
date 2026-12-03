package com.techweb.regexriddle.security.service.authuserdetails;

import com.techweb.regexriddle.exception.exception.NotFoundException;
import com.techweb.regexriddle.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AuthUserDetailsServiceImpl implements UserDetailsService
{
    private final PlayerRepository playerRepository;

    @Autowired
    public AuthUserDetailsServiceImpl(
            final PlayerRepository playerRepository)
    {
        this.playerRepository = playerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws NotFoundException
    {
        var player = playerRepository.findByUsername(username);

        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        List<GrantedAuthority> roles = new ArrayList<>();

        roles.add(new SimpleGrantedAuthority("ROLE_USER"));

        return User.builder()
                .username(player.getUsername())
                .password(player.getPassword())
                .authorities(roles)
                .build();
    }
}
