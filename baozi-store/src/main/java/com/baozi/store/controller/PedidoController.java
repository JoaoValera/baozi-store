package com.baozi.store.controller;
import com.baozi.store.model.*;
import com.baozi.store.repository.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.dao.DataIntegrityViolationException;
import java.util.List;
@RestController @RequestMapping("/pedidos")
public class PedidoController {
 private final PedidoRepository repo; private final ClienteRepository clientes; private final ProdutoRepository produtos;
 public PedidoController(PedidoRepository repo, ClienteRepository clientes, ProdutoRepository produtos) { this.repo=repo;this.clientes=clientes; this.produtos=produtos; }
 @PostMapping public ResponseEntity<Pedido> criar(@RequestBody Pedido item) { if (item.getClienteId()==null || item.getProdutoId()==null || item.getQuantidade()==null || item.getQuantidade()<=0 || !clientes.existsById(item.getClienteId()) || !produtos.existsById(item.getProdutoId())) return ResponseEntity.badRequest().build(); item.setId(null); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(item)); }
 @GetMapping public List<Pedido> listar() { return repo.findAll(); }
 @GetMapping("/{id}") public ResponseEntity<Pedido> consultar(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build()); }
 @DeleteMapping("/{id}") public ResponseEntity<Void> excluir(@PathVariable Long id) { if(!repo.existsById(id)) return ResponseEntity.notFound().build(); try { repo.deleteById(id); return ResponseEntity.noContent().build(); } catch(DataIntegrityViolationException e) { return ResponseEntity.status(HttpStatus.CONFLICT).build(); } }
}
