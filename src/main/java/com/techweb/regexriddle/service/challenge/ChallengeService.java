package com.techweb.regexriddle.service.challenge;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import com.techweb.regexriddle.dto.challenge.ChallengeDto;
import com.techweb.regexriddle.dto.challenge.ChallengeGuessesDto;
import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.exception.exception.NotFoundException;

import java.util.List;

public interface ChallengeService
{
    List<ChallengeInfoDto> selectAllChallenges();
    ChallengeDto selectChallenge(Long id) throws NotFoundException;
    List<ChallengeInfoDto> selectChallengesByCreator(String username);
    ChallengeGuessesDto selectChallengeGuesses(Long id) throws NotFoundException;
    ChallengeControlStringsDto selectChallengeControlStrings(Long id) throws NotFoundException;

    void updateChallengeGuesses(Long id) throws NotFoundException;

    void deleteChallenge(Long id) throws NotFoundException;
}
