package com.techweb.regexriddle.dto.challenge;

import com.techweb.regexriddle.dto.player.PlayerInfoDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChallengeDto
{
    private String regex;
    private String example;
    private String counterExample;
    private PlayerInfoDto creator;
}
