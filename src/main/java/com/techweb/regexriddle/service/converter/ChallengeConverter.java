package com.techweb.regexriddle.service.converter;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeDto;
import com.techweb.regexriddle.dto.challenge.ChallengeGuessesDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.dto.controlstring.ControlStringDto;
import com.techweb.regexriddle.dto.player.PlayerDto;
import com.techweb.regexriddle.entity.Challenge;
import com.techweb.regexriddle.entity.Player;
import com.techweb.regexriddle.exception.exception.NotFoundException;
import org.modelmapper.ModelMapper;

import java.util.List;

public class ChallengeConverter
{
    private ChallengeConverter(){}

    public static ChallengeDto convertToDto(Challenge challenge, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(challenge == null)
            throw new NotFoundException("Challenge non trovata.");

        return modelMapper.map(challenge, ChallengeDto.class);
    }

    public static List<ChallengeDto> convertToDto(List<Challenge> challenges, ModelMapper modelMapper)
            throws NotFoundException
    {
        return challenges
                .stream()
                .map(challenge -> convertToDto(challenge, modelMapper))
                .toList();
    }

    public static ChallengeInfoDto convertToInfoDto(Challenge challenge, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(challenge == null)
            throw new NotFoundException("Challenge non trovata.");

        return modelMapper.map(challenge, ChallengeInfoDto.class);
    }

    public static List<ChallengeInfoDto> convertToInfoDto(List<Challenge> challenges, ModelMapper modelMapper)
            throws NotFoundException
    {
        return challenges
                .stream()
                .map(challenge -> convertToInfoDto(challenge, modelMapper))
                .toList();
    }

    public static ChallengeGuessesDto convertToGuessesDto(Challenge challenge, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(challenge == null)
            throw new NotFoundException("Challenge non trovata.");

        return modelMapper.map(challenge, ChallengeGuessesDto.class);
    }

    public static List<ChallengeGuessesDto> convertToGuessesDto(List<Challenge> challenges, ModelMapper modelMapper)
            throws NotFoundException
    {
        return challenges
                .stream()
                .map(challenge -> convertToGuessesDto(challenge, modelMapper))
                .toList();
    }

    public static ChallengeControlStringsDto convertToControlStringsDto(Challenge challenge, ModelMapper modelMapper)
            throws NotFoundException
    {
        if(challenge == null)
            throw new NotFoundException("Challenge non trovata.");

        var challengeDto = modelMapper.map(challenge, ChallengeControlStringsDto.class);

        challenge.getControlStrings().forEach(
                controlString -> {
                    if(controlString.getType())
                        challengeDto.getCorrectStrings().add(
                                new ControlStringDto(controlString.getContent()));
                    else
                        challengeDto.getIncorrectStrings().add(
                                new ControlStringDto(controlString.getContent()));
                });

        return challengeDto;
    }

    public static List<ChallengeControlStringsDto> convertToControlStringsDto(List<Challenge> challenges, ModelMapper modelMapper)
            throws NotFoundException
    {
        return challenges
                .stream()
                .map(challenge -> convertToControlStringsDto(challenge, modelMapper))
                .toList();
    }
}
