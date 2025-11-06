package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
class Produto {

  private @Id @GeneratedValue Long id;
  private String nome;
  private double preco;

  Produto() {}

  Produto(String nome, double preco) {
    this.nome = nome;
    this.preco = preco;
  }

  public Long getId() { return id; }
  public String getNome() { return nome; }
  public double getPreco() { return preco; }

  public void setId(Long id) { this.id = id; }
  public void setNome(String nome) { this.nome = nome; }
  public void setPreco(double preco) { this.preco = preco; }

  @Override
  public String toString() {
    return "Produto{id=" + id + ", nome='" + nome + "', preco=" + preco + "}";
  }
}
