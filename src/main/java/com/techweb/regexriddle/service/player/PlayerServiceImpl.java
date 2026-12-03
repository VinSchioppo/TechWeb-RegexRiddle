package com.techweb.regexriddle.service.player;

import com.techweb.regexriddle.dto.player.*;
import com.techweb.regexriddle.exception.exception.ConstraintViolationException;
import com.techweb.regexriddle.service.converter.PlayerConverter;
import com.techweb.regexriddle.dto.player.PlayerChallengesDto;
import com.techweb.regexriddle.exception.exception.DuplicateException;
import com.techweb.regexriddle.exception.exception.MissingFieldsException;
import com.techweb.regexriddle.exception.exception.NotFoundException;
import com.techweb.regexriddle.repository.PlayerRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(rollbackFor = {
        MissingFieldsException.class,
        NotFoundException.class,
        DuplicateException.class,
        ConstraintViolationException.class
})
public class PlayerServiceImpl implements PlayerService
{
    private final PlayerRepository playerRepository;

    private final ModelMapper modelMapper;

    private final PasswordEncoder passwordEncoder;

    @Autowired
    PlayerServiceImpl(final PlayerRepository playerRepository,
                      final ModelMapper modelMapper,
                      final PasswordEncoder passwordEncoder)
    {
        this.playerRepository = playerRepository;
        this.modelMapper = modelMapper;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PlayerInfoDto> selectAllPlayers()
    {
        return PlayerConverter.convertToInfoDto(
                playerRepository.findAll(), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public PlayerDto selectPlayer(String username)
            throws NotFoundException
    {
        return PlayerConverter.convertToDto(
                playerRepository.findByUsername(username), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public PlayerChallengesDto selectPlayerChallenges(String username)
            throws NotFoundException
    {
        return PlayerConverter.convertToChallengesDto(
                playerRepository.findByUsername(username), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public PlayerGuessesDto selectPlayerGuesses(String username)
            throws NotFoundException
    {
        return PlayerConverter.convertToGuessesDto(
                playerRepository.findByUsername(username), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public PlayerGuessesDto selectPlayerGuessesChallenge(String username, Long challenge)
            throws NotFoundException
    {
        return PlayerConverter.convertToGuessesDto(
                playerRepository.findByUsernameAndGuessesChallengeChallengeId(username, challenge), modelMapper);
    }

    @Override
    public void insertPlayer(PlayerUserInfoDto player)
            throws MissingFieldsException, ConstraintViolationException, DuplicateException
    {
        if(player == null)
            throw new MissingFieldsException("È necessario un body per esegire questa richiesta.");

        if(player.getUsername() == null || player.getUsername().isEmpty() ||
        player.getPassword() == null || player.getPassword().isEmpty())
            throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

        if(player.getPassword().length() < 6 || player.getPassword().length() > 16)
            throw new ConstraintViolationException("Password deve contenere tra 6 e 16 caratteri.");

        if(playerRepository.existsByUsername(player.getUsername()))
            throw new DuplicateException("L'utente esiste già.");

        player.setPassword(passwordEncoder.encode(player.getPassword()));

        playerRepository.saveAndFlush(
                PlayerConverter.convertFromUserInfoDto(player, modelMapper));
    }

    @Override
    public void insertChallenge(String username, PlayerChallengesDto challenges)
            throws MissingFieldsException, NotFoundException, ConstraintViolationException, DuplicateException
    {
        if(challenges == null)
            throw new MissingFieldsException("È necessario un body per esegire questa richiesta.");

        if(challenges.getChallenges() == null || challenges.getChallenges().isEmpty())
            throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

        playerRepository.saveAndFlush(PlayerConverter.convertFromChallengesDto(
                playerRepository.findByUsername(username), challenges, modelMapper));
    }

    @Override
    public void insertGuess(String username, PlayerGuessesDto guesses)
            throws MissingFieldsException, NotFoundException, DuplicateException
    {
        if(guesses == null)
            throw new MissingFieldsException("È necessario un body per esegire questa richiesta.");

        if(guesses.getGuesses() == null || guesses.getGuesses().isEmpty())
            throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

        playerRepository.saveAndFlush(PlayerConverter.convertFromGuessesDto(
                playerRepository.findByUsername(username), guesses, modelMapper));
    }

    @Override
    public void updatePassword(String username, PlayerUserInfoDto password)
            throws MissingFieldsException, NotFoundException, ConstraintViolationException
    {
        if(password == null)
            throw new MissingFieldsException("È necessario un body per esegire questa richiesta.");

        if(password.getPassword() == null || password.getPassword().isEmpty())
            throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

        var player = playerRepository.findByUsername(username);

        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        if(password.getPassword().length() < 6 || password.getPassword().length() > 16)
            throw new ConstraintViolationException("Password deve contenere tra 6 e 16 caratteri.");

        player.setPassword(passwordEncoder.encode(password.getPassword()));

        playerRepository.saveAndFlush(player);
    }

    @Override
    public void updatePlayer(String username, PlayerInfoDto playerDto)
            throws MissingFieldsException, NotFoundException
    {
        if(playerDto == null)
            throw new MissingFieldsException("È necessario un body per esegire questa richiesta.");

        if((playerDto.getDisplayName() == null || playerDto.getDisplayName().isEmpty()) &&
        playerDto.getIcon() == null)
            throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

        playerRepository.saveAndFlush(PlayerConverter.convertFromInfoDto(
                playerRepository.findByUsername(username), playerDto));

    }

    @Override
    public void deletePlayer(String username)
            throws NotFoundException
    {
        var player = playerRepository.findByUsername(username);

        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        playerRepository.delete(player);
    }
}
