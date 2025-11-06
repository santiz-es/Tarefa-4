package com.example.demo;

class ProdutoNotFoundException extends RuntimeException {
  ProdutoNotFoundException(Long id) {
    super("Não foi encontrado o produto com ID " + id);
  }
}