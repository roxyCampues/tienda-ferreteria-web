package com.ale.ferreteria_tienda.service;

import com.ale.ferreteria_tienda.model.Producto;
import com.ale.ferreteria_tienda.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Optional<Producto> obtenerPorId(Long id) {
        return productoRepository.findById(id);
    }

    public Optional<Producto> obtenerPorCodigoBarras(String codigoBarras) {
        return productoRepository.findByCodigoBarras(codigoBarras);
    }

    public Optional<Producto> obtenerPorCodigoQr(String codigoQr) {
        return productoRepository.findByCodigoQr(codigoQr);
    }

    public Producto guardar(Producto producto) {
        return productoRepository.save(producto);
    }

    public void eliminar(Long id) {
        productoRepository.deleteById(id);
    }
    public List<Producto> obtenerProductosBajoStock() {
        return productoRepository.obtenerProductosBajoStock();
    }
    
}