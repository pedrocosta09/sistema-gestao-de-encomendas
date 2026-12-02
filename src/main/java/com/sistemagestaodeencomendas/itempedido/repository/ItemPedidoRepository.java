package com.sistemagestaodeencomendas.itempedido.repository;

import com.sistemagestaodeencomendas.itempedido.entity.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
}