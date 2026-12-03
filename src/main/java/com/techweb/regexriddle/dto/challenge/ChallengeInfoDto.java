package com.techweb.regexriddle.dto.challenge;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChallengeInfoDto
{
    private Long id;
    private String regex;
    private String creator;
}
