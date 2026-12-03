package com.techweb.regexriddle.dto.guess;

import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuessPlayerDto
{
    private String content;
    private Boolean matchedCorrectStrings;
    private Boolean matchedIncorrectStrings;
    private Boolean isCorrect;
    private ChallengeInfoDto challenge;
}
