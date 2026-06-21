package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.Data;

@Data
public class Producto {

    private int idProducto;
    private int idCategoria;
    private int idLaboratorio;
    private String codigoProducto;
    private String nombreProducto;
    private String descripcion;
    private BigDecimal precio;
    private LocalDate fechaVencimiento;
    private boolean estado;
}