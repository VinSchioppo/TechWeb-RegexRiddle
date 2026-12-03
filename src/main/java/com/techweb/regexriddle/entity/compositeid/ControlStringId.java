package com.techweb.regexriddle.entity.compositeid;

import com.techweb.regexriddle.entity.Challenge;
import lombok.Data;

@Data
public class ControlStringId
{
    private String content;
    private Boolean type;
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
