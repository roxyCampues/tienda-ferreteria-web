package com.ale.ferreteria_tienda.controller;

import com.ale.ferreteria_tienda.model.Venta;
import com.ale.ferreteria_tienda.service.VentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin(origins = "*")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public List<Venta> listarVentas() {
        return ventaService.obtenerTodas();
    }

    @PostMapping
    public Venta registrarVenta(@RequestParam Long productoId, @RequestParam Integer cantidad) {
        return ventaService.registrarVenta(productoId, cantidad);
    }
}