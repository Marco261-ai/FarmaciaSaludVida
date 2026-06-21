package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "inventarios")
public class InventarioEntity {

    @Id
    private int idInventario;
    private int idFarmacia;
    private int idProducto;
    private int stockActual;
    private int stockMinimo;
    private LocalDateTime fechaActualizacion;
}