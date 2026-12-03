package com.techweb.regexriddle.dto.guess;

import com.techweb.regexriddle.dto.player.PlayerInfoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GuessChallengeDto
{
    private String content;
    private Boolean isCorrect;
    private PlayerInfoDto player;
}
