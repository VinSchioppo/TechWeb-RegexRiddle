package com.techweb.regexriddle.exception.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ConstraintViolationException extends RuntimeException
{
  private final String message;

  public ConstraintViolationException(final String message)
  {
    super(message);
    this.message = message;
  }
}
