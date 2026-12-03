package com.ale.ferreteria_tienda.service;

import com.ale.ferreteria_tienda.model.Producto;
import com.ale.ferreteria_tienda.model.Venta;
import com.ale.ferreteria_tienda.repository.ProductoRepository;
import com.ale.ferreteria_tienda.repository.VentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Venta> obtenerTodas() {
        return ventaRepository.findAll();
    }

    @Transactional
    public Venta registrarVenta(Long productoId, Integer cantidad) {
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        // Convertimos la cantidad recibida a BigDecimal para comparar y restar
        BigDecimal cantidadBD = BigDecimal.valueOf(cantidad);

        if (producto.getStockActual().compareTo(cantidadBD) < 0) {
            throw new IllegalArgumentException("Stock insuficiente para realizar la venta");
        }

        // 1. Descontar stock usando .subtract() de BigDecimal
        producto.setStockActual(producto.getStockActual().subtract(cantidadBD));
        productoRepository.save(producto);

        // 2. Calcular total y guardar venta
        BigDecimal precioUnitario = producto.getPrecioUnitario();
        BigDecimal totalBD = precioUnitario.multiply(cantidadBD);

        Double precioUnitarioDouble = precioUnitario.doubleValue();
        Double totalDouble = totalBD.doubleValue();

        Venta venta = new Venta(producto, cantidad, precioUnitarioDouble, totalDouble);
        venta.setFecha(LocalDateTime.now());

        return ventaRepository.save(venta);
    }
}