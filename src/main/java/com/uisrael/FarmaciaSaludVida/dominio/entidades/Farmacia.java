package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import lombok.Data;

@Data
public class Farmacia {

    private int idFarmacia;
    private String nombre;
    private String direccion;
    private String zonaGeografica;
    private String telefono;
    private boolean estado;
}