package com.techweb.regexriddle.dto.challenge;

import com.techweb.regexriddle.dto.guess.GuessChallengeDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChallengeGuessesDto
{
    private List<GuessChallengeDto> guesses;
}
