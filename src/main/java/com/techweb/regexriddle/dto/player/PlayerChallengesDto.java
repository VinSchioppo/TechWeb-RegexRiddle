package com.techweb.regexriddle.dto.player;

import com.techweb.regexriddle.dto.challenge.ChallengeControlStringsDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerChallengesDto
{
    private List<ChallengeControlStringsDto> challenges = new ArrayList<>();
}
