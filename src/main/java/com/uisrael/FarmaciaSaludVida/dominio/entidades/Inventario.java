package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Inventario {

    private int idInventario;
    private int idFarmacia;
    private int idProducto;
    private int stockActual;
    private int stockMinimo;
    private LocalDateTime fechaActualizacion;
}