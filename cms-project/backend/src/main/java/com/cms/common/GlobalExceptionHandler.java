package com.cms.common;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(RuntimeException.class)
  public Result<Void> handle(RuntimeException e){ return Result.fail(500,e.getMessage()); }
}
