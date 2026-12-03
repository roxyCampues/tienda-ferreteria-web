package com.ale.ferreteria_tienda.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_barras", unique = true)
    private String codigoBarras;

    @Column(name = "codigo_qr", unique = true)
    private String codigoQr;

    @Column(nullable = false, length = 150)
    private String nombre;

    private String descripcion;

    @Column(name = "linea_producto")
    private String lineaProducto = "ESTANDAR";

    @Column(name = "es_a_granel")
    private Boolean esAGranel = false;

    @Column(name = "fraccion_minima", precision = 10, scale = 2)
    private BigDecimal fraccionMinima = new BigDecimal("1.00");

    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;

    @Column(name = "stock_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal stockActual = BigDecimal.ZERO;

    @Column(name = "stock_minimo", precision = 10, scale = 2)
    private BigDecimal stockMinimo = new BigDecimal("5.00");

    private Boolean activo = true;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn = LocalDateTime.now();
}