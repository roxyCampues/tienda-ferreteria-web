package com.ale.ferreteria_tienda.repository;

import com.ale.ferreteria_tienda.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    Optional<Producto> findByCodigoBarras(String codigoBarras);
    Optional<Producto> findByCodigoQr(String codigoQr);

    // Consulta para productos con stock bajo o agotado
    @Query("SELECT p FROM Producto p WHERE p.stockActual <= p.stockMinimo AND p.activo = true")
    List<Producto> obtenerProductosBajoStock();
}