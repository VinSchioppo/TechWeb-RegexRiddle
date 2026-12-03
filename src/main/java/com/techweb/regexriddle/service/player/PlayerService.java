package com.techweb.regexriddle.service.player;

import com.techweb.regexriddle.dto.player.*;
import com.techweb.regexriddle.dto.player.PlayerGuessesDto;
import com.techweb.regexriddle.exception.exception.ConstraintViolationException;
import com.techweb.regexriddle.exception.exception.DuplicateException;
import com.techweb.regexriddle.exception.exception.MissingFieldsException;
import com.techweb.regexriddle.exception.exception.NotFoundException;

import java.util.List;

public interface PlayerService
{
    List<PlayerInfoDto> selectAllPlayers();
    PlayerDto selectPlayer(String username) throws NotFoundException;
    PlayerChallengesDto selectPlayerChallenges(String username) throws NotFoundException;
    PlayerGuessesDto selectPlayerGuesses(String username) throws NotFoundException;
    PlayerGuessesDto selectPlayerGuessesChallenge(String username, Long challenge) throws NotFoundException;

    void insertPlayer(PlayerUserInfoDto player) throws MissingFieldsException, ConstraintViolationException, DuplicateException;
    void insertChallenge(String username, PlayerChallengesDto challenges) throws MissingFieldsException, NotFoundException, ConstraintViolationException, DuplicateException;
    void insertGuess(String username, PlayerGuessesDto guesses) throws MissingFieldsException, NotFoundException, DuplicateException;

    void updatePassword(String username, PlayerUserInfoDto password) throws MissingFieldsException, NotFoundException, ConstraintViolationException;
    void updatePlayer(String username, PlayerInfoDto playerDto) throws MissingFieldsException, NotFoundException;

    void deletePlayer(String username) throws NotFoundException;
}
