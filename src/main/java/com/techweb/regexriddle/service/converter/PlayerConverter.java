package com.techweb.regexriddle.service.converter;

import com.techweb.regexriddle.dto.controlstring.ControlStringDto;
import com.techweb.regexriddle.dto.player.*;
import com.techweb.regexriddle.entity.ControlString;
import com.techweb.regexriddle.entity.Player;
import com.techweb.regexriddle.exception.exception.ConstraintViolationException;
import com.techweb.regexriddle.exception.exception.DuplicateException;
import com.techweb.regexriddle.exception.exception.MissingFieldsException;
import com.techweb.regexriddle.exception.exception.NotFoundException;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class PlayerConverter
{
    private static final int MAX_CONTROL_STRING = 5;

    private PlayerConverter(){}

    public static PlayerDto convertToDto(Player player, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        return modelMapper.map(player, PlayerDto.class);
    }

    public static List<PlayerDto> convertToDto(List<Player> players, ModelMapper modelMapper)
            throws NotFoundException
    {
        return players
                .stream()
                .map(player -> convertToDto(player, modelMapper))
                .toList();
    }

    public static PlayerInfoDto convertToInfoDto(Player player, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        return modelMapper.map(player, PlayerInfoDto.class);
    }

    public static List<PlayerInfoDto> convertToInfoDto(List<Player> players, ModelMapper modelMapper)
            throws NotFoundException
    {
        return players
                .stream()
                .map(player -> convertToInfoDto(player, modelMapper))
                .toList();
    }

    public static PlayerChallengesDto convertToChallengesDto(Player player, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        PlayerChallengesDto playerDto = modelMapper.map(player, PlayerChallengesDto.class);

        for(int i = 0; i < player.getChallenges().size(); i++)
        {
            for(var controlString : player.getChallenges().get(i).getControlStrings())
            {
                if(controlString.getType())
                    playerDto.getChallenges().get(i)
                            .getCorrectStrings().add(new ControlStringDto(controlString.getContent()));
                else
                    playerDto.getChallenges().get(i)
                            .getIncorrectStrings().add(new ControlStringDto(controlString.getContent()));
            }
        }

        return playerDto;
    }

    public static List<PlayerChallengesDto> convertToChallengesDto(List<Player> players, ModelMapper modelMapper)
            throws NotFoundException
    {
        return players
                .stream()
                .map(player -> convertToChallengesDto(player, modelMapper))
                .toList();
    }

    public static PlayerGuessesDto convertToGuessesDto(Player player, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        return modelMapper.map(player, PlayerGuessesDto.class);
    }

    public static List<PlayerGuessesDto> convertToGuessesDto(List<Player> players, ModelMapper modelMapper)
            throws NotFoundException
    {
        return players
                .stream()
                .map(player -> convertToGuessesDto(player, modelMapper))
                .toList();
    }

    public static Player convertFromUserInfoDto(PlayerUserInfoDto playerRegisterDto, ModelMapper modelMapper)
    {
        return modelMapper.map(playerRegisterDto, Player.class);
    }

    public static Player convertFromInfoDto(Player player, PlayerInfoDto playerDto)
            throws NotFoundException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        if(playerDto.getDisplayName() != null && !playerDto.getDisplayName().isEmpty())
            player.setDisplayName(playerDto.getDisplayName());

        if(playerDto.getIcon() != null)
            player.setIcon(playerDto.getIcon());

        return player;
    }

    public static Player convertFromChallengesDto(
            Player player, PlayerChallengesDto playerDto, ModelMapper modelMapper)
            throws MissingFieldsException, NotFoundException, ConstraintViolationException, DuplicateException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        Player tmpPlayer =  modelMapper.map(playerDto, Player.class);
        for(int i = 0; i < tmpPlayer.getChallenges().size(); i++)
        {
            var challenge = tmpPlayer.getChallenges().get(i);

            if(playerDto.getChallenges().get(i).getCorrectStrings() == null)
                playerDto.getChallenges().get(i).setCorrectStrings(new ArrayList<>());

            if(playerDto.getChallenges().get(i).getIncorrectStrings() == null)
                playerDto.getChallenges().get(i).setIncorrectStrings(new ArrayList<>());

            if(challenge.getRegex() == null || challenge.getRegex().isEmpty() ||
            challenge.getExample() == null || challenge.getExample().isEmpty() ||
            challenge.getCounterExample() == null || challenge.getCounterExample().isEmpty())
                throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

            Pattern p;
            try {
                p = Pattern.compile(challenge.getRegex());
            } catch (PatternSyntaxException exception) {
                throw new ConstraintViolationException("Il pattern inserito non è un regex valido.");
            }

            if(!p.matcher(challenge.getExample()).matches())
                throw new ConstraintViolationException("L'esempio inserita non rispetta il regex pattern.");

            if(p.matcher(challenge.getCounterExample()).matches())
                throw new ConstraintViolationException("Il controesempio inserita rispetta il regex pattern.");

            if(playerDto.getChallenges().get(i).getCorrectStrings().size() > MAX_CONTROL_STRING ||
            playerDto.getChallenges().get(i).getIncorrectStrings().size() > MAX_CONTROL_STRING)
                throw new ConstraintViolationException("È stato inserito un numero eccessivo di control strings.");

            for(var controlString : playerDto.getChallenges().get(i).getCorrectStrings())
            {
                if(controlString.getContent() == null || controlString.getContent().isEmpty())
                    throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

                if(!p.matcher(controlString.getContent()).matches())
                    throw new ConstraintViolationException("La control string di esempio inserita non rispetta il regex pattern.");

                ControlString tmpString = modelMapper.map(controlString, ControlString.class);
                tmpString.setType(true);
                tmpString.setChallenge(challenge);
                challenge.getControlStrings().add(tmpString);
            }

            for(var controlString : playerDto.getChallenges().get(i).getIncorrectStrings())
            {
                if(controlString.getContent() == null || controlString.getContent().isEmpty())
                    throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

                if(p.matcher(controlString.getContent()).matches())
                    throw new ConstraintViolationException("La control string di controesempio inserita rispetta il regex pattern.");

                ControlString tmpString = modelMapper.map(controlString, ControlString.class);
                tmpString.setType(false);
                tmpString.setChallenge(challenge);
                challenge.getControlStrings().add(tmpString);
            }

            Set<ControlString> actualControlStrings = new HashSet<>(challenge.getControlStrings());

            if(actualControlStrings.size() < challenge.getControlStrings().size())
                throw new DuplicateException("Non si può inserire la stessa control string più di una volta.");

            challenge.setCreator(player);
            player.getChallenges().add(challenge);
        }

        return player;
    }

    public static Player convertFromGuessesDto(
            Player player, PlayerGuessesDto playerDto, ModelMapper modelMapper)
            throws MissingFieldsException, NotFoundException, ConstraintViolationException, DuplicateException
    {
        if(player == null)
            throw new NotFoundException("Utente non trovato.");

        Player tmpPlayer =  modelMapper.map(playerDto, Player.class);

        for(var guess : tmpPlayer.getGuesses())
        {
            if (guess.getContent() == null || guess.getContent().isEmpty() ||
                guess.getChallenge() == null || guess.getChallenge().getChallengeId() == null)
                throw new MissingFieldsException("Uno o più campi richiesti sono vuoti.");

            player.getChallenges().forEach(challenge -> {
                if(challenge.getChallengeId().equals(guess.getChallenge().getChallengeId()))
                    throw new ConstraintViolationException("Non è possibile inserire una guess ad una challenge di cui si è creatore.");
            });

            try {
                Pattern.compile(guess.getContent());
            } catch (PatternSyntaxException exception) {
                throw new ConstraintViolationException("Il pattern inserito non è un regex valido.");
            }

            guess.setMatchedCorrectStrings(null);
            guess.setMatchedIncorrectStrings(null);
            guess.setIsCorrect(null);
            guess.setPlayer(player);

            player.getGuesses().forEach(playerGuess -> {
                if(playerGuess.getContent().equals(guess.getContent()) &&
                playerGuess.getChallenge().getChallengeId().equals(guess.getChallenge().getChallengeId()))
                    throw new DuplicateException("È già stata data questa risposta.");
            });

            player.getGuesses().add(guess);
        }

        return player;
    }
}
