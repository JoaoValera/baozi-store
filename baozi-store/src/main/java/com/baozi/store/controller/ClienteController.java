package com.baozi.store.controller;
import com.baozi.store.model.*;
import com.baozi.store.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController @RequestMapping("/clientes")
public class ClienteController {
 private final ClienteRepository repo; 
 public ClienteController(ClienteRepository repo) { this.repo=repo; }
 @PostMapping public ResponseEntity<Cliente> criar(@RequestBody Cliente item) {  item.setId(null); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(item)); }
 @GetMapping public List<Cliente> listar() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Cliente> consultar(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build()); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); try { repo.deleteById(id); return ResponseEntity.noContent().build(); } catch(DataIntegrityViolationException e) { return ResponseEntity.status(HttpStatus.CONFLICT).build(); } }
}
