package com.techweb.regexriddle.exception.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotFoundException extends RuntimeException
{
    private final String message;

    public NotFoundException(final String message)
    {
        super(message);
        this.message = message;
    }
}
