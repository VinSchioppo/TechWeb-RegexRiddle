package com.techweb.regexriddle.dto.player;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerInfoDto
{
    private String username;
    private String displayName;
    private byte[] icon;
}
