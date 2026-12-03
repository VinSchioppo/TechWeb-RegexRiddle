package com.techweb.regexriddle.service.challenge;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeDto;
import com.techweb.regexriddle.dto.challenge.ChallengeGuessesDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.exception.exception.NotFoundException;
import com.techweb.regexriddle.repository.ChallengeRepository;
import com.techweb.regexriddle.service.converter.ChallengeConverter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.regex.Pattern;

@Service
@Transactional(rollbackFor = {
        NotFoundException.class
})
public class ChallengeServiceImpl implements ChallengeService
{

    private final ChallengeRepository challengeRepository;

    private final ModelMapper modelMapper;

    @Autowired
    public ChallengeServiceImpl(
            final ChallengeRepository challengeRepository,
            final ModelMapper modelMapper)
    {
        this.challengeRepository = challengeRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChallengeInfoDto> selectAllChallenges()
    {
        return ChallengeConverter.convertToInfoDto(
                challengeRepository.findAll(), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public ChallengeDto selectChallenge(Long id)
            throws NotFoundException
    {
        return ChallengeConverter.convertToDto(
                challengeRepository.findByChallengeId(id), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChallengeInfoDto> selectChallengesByCreator(String username)
    {
        return ChallengeConverter.convertToInfoDto(
                challengeRepository.findByCreatorUsername(username), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public ChallengeGuessesDto selectChallengeGuesses(Long id)
            throws NotFoundException
    {
        return ChallengeConverter.convertToGuessesDto(
                challengeRepository.findByChallengeId(id), modelMapper);
    }

    @Override
    @Transactional(readOnly = true)
    public ChallengeControlStringsDto selectChallengeControlStrings(Long id)
            throws NotFoundException
    {
        return ChallengeConverter.convertToControlStringsDto(
                challengeRepository.findByChallengeId(id), modelMapper);
    }

    @Override
    public void updateChallengeGuesses(Long id) throws NotFoundException
    {
        var challenge = challengeRepository.findByChallengeId(id);

        Pattern challengePattern = Pattern.compile(challenge.getRegex());

        challenge.getGuesses().forEach(guess -> {
           if(guess.getIsCorrect() == null)
           {
               guess.setIsCorrect(challengePattern.matcher(guess.getContent()).matches());

               int matchedCorrectStrings = 0;
               int matchedIncorrectStrings = 0;
               Pattern guessPattern = Pattern.compile(guess.getContent());

               for(var controlString : challenge.getControlStrings())
               {
                   if(guessPattern.matcher(controlString.getContent()).matches())
                   {
                       if(controlString.getType())
                           matchedCorrectStrings++;
                       else
                           matchedIncorrectStrings++;
                   }
               }

               guess.setMatchedCorrectStrings(matchedCorrectStrings);
               guess.setMatchedIncorrectStrings(matchedIncorrectStrings);
           }
        });

        challengeRepository.saveAndFlush(challenge);
    }

    @Override
    public void deleteChallenge(Long id)
            throws NotFoundException
    {
        var challenge = challengeRepository.findByChallengeId(id);

        if(challenge == null)
            throw new NotFoundException("Challenge non trovata.");

        challengeRepository.delete(challenge);
    }
}
