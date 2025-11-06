package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
class ProdutoNotFoundAdvice {
  @ResponseBody
  @ExceptionHandler(ProdutoNotFoundException.class)
  @ResponseStatus(HttpStatus.NOT_FOUND)
  String produtoNotFoundHandler(ProdutoNotFoundException ex) {
    return ex.getMessage();
  }
}