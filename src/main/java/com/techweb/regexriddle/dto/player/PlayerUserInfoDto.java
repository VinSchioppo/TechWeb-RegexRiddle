package com.techweb.regexriddle.dto.player;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerUserInfoDto
{
    private String username;
    private String password;
}
