package com.techweb.regexriddle.dto.challenge;

import com.techweb.regexriddle.dto.controlstring.ControlStringDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChallengeControlStringsDto
{
    private String id;
    private String regex;
    private String example;
    private String counterExample;

    private List<ControlStringDto> correctStrings = new ArrayList<>();
    private List<ControlStringDto> incorrectStrings = new ArrayList<>();
}
