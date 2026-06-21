package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "productos")
public class ProductoEntity {

    @Id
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