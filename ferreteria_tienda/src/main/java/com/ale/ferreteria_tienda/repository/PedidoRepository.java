package com.ale.ferreteria_tienda.repository;

import com.ale.ferreteria_tienda.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    // Método para buscar por estado
    List<Pedido> findByEstado(String estado);

    // Método corregido con la variable de fecha 'creadoEn'
    List<Pedido> findByCreadoEnBetween(LocalDateTime inicio, LocalDateTime fin);
}