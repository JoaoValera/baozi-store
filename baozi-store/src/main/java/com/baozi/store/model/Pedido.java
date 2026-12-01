package com.baozi.store.model;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity
public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 @Column(name="clienteId", nullable=false)
 private Long clienteId;
 @ManyToOne @JoinColumn(name="clienteId", insertable=false, updatable=false)
 private Cliente cliente;
 @Column(name="produtoId", nullable=false)
 private Long produtoId;
 @ManyToOne @JoinColumn(name="produtoId", insertable=false, updatable=false)
 private Produto produto;
 private Integer quantidade;
 public Long getId() { return id; }
 public void setId(Long id) { this.id=id; }
 public Long getClienteId() { return clienteId; }
 public void setClienteId(Long clienteId) { this.clienteId=clienteId; }
 public Long getProdutoId() { return produtoId; }
 public void setProdutoId(Long produtoId) { this.produtoId=produtoId; }
 public Integer getQuantidade() { return quantidade; }
 public void setQuantidade(Integer quantidade) { this.quantidade=quantidade; }
}
