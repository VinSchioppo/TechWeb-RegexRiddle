package com.techweb.regexriddle.entity.compositeid;

import com.techweb.regexriddle.entity.Challenge;
import com.techweb.regexriddle.entity.Player;
import lombok.Data;

@Data
public class GuessId
{
    private String content;
    private Player player;
    private Challenge challenge;

    @Override
    public boolean equals(Object obj)
    {
        return super.equals(obj);
    }

    @Override
    public int hashCode()
    {
        return super.hashCode();
    }
}
