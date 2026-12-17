package com.example.produtos;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ProdutoController {
	private final ProdutoRepository repository;
	
	public ProdutoController(ProdutoRepository repository) {
	    this.repository = repository;
	}
	
	@GetMapping("/produtos")
	public List<Produto> listar() {
	    return repository.findAll();
	}
	
	@PostMapping("/produtos")
		public ResponseEntity<Produto> cadastrar(@RequestBody Produto produto) {
		    if (repository.existsById(produto.getCodigo())) {
		        return ResponseEntity.badRequest().build();
		    }
	
		    Produto salvo = repository.save(produto);
		    return ResponseEntity.status(HttpStatus.CREATED).body(salvo)
		
	}
	
	@GetMapping("/produtos/{codigo}")
	public ResponseEntity<Produto> buscarPorCodigo(@PathVariable Integer codigo) {
	    return repository.findById(codigo)
	            .map(ResponseEntity::ok)
	            .orElseGet(() -> ResponseEntity.notFound().build());
	}
	
	@PutMapping("/produtos/{codigo}")
	public ResponseEntity<Produto> atualizar(
	        @PathVariable Integer codigo,
	        @RequestBody Produto produto) {

	    if (!repository.existsById(codigo)) {
	        return ResponseEntity.badRequest().build();
	    }

	    produto.setCodigo(codigo);
	    Produto atualizado = repository.save(produto);

	    return ResponseEntity.ok(atualizado);
	}
	
	@DeleteMapping("/produto/{codigo}")
	public ResponseEntity<Void> deletar(@PathVariable Integer codigo) {
	    if (!repository.existsById(codigo)) {
	        return ResponseEntity.badRequest().build();
	    }

	    repository.deleteById(codigo);
	    return ResponseEntity.ok().build();
	}
}
