package com.techweb.regexriddle.dto.player;

import com.techweb.regexriddle.dto.challenge.ChallengeInfoDto;
import com.techweb.regexriddle.dto.guess.GuessPlayerDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerDto
{
    private String displayName;
    private Byte[] icon;

    private List<ChallengeInfoDto> challenges = new ArrayList<>();
    private List<GuessPlayerDto> guesses = new ArrayList<>();
}
