package com.example.demo;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")

class ProdutoController {
    
  private final ProdutoRepository repository;

  ProdutoController(ProdutoRepository repository) {
    this.repository = repository;
  }

  @GetMapping("/produtos")
  List<Produto> all() {
    return repository.findAll();
  }

  @PostMapping("/produtos")
  Produto newProduto(@RequestBody Produto newProduto) {
    return repository.save(newProduto);
  }

  @GetMapping("/produtos/{id}")
  Produto one(@PathVariable Long id) {
    return repository.findById(id)
      .orElseThrow(() -> new ProdutoNotFoundException(id));
  }

  @PutMapping("/produtos/{id}")
  Produto replaceProduto(@RequestBody Produto newProduto, @PathVariable Long id) {
    return repository.findById(id)
      .map(produto -> {
        produto.setNome(newProduto.getNome());
        produto.setPreco(newProduto.getPreco());
        return repository.save(produto);
      })
      .orElseGet(() -> {
        newProduto.setId(id);
        return repository.save(newProduto);
      });
  }

  @DeleteMapping("/produtos/{id}")
  void deleteProduto(@PathVariable Long id) {
    repository.deleteById(id);
  }
}
