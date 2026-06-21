package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import lombok.Data;

@Data
public class Cliente {

    private int idCliente;
    private String identificacion;
    private String nombreCliente;
    private String tipoCliente;
    private String telefono;
    private String correo;
    private String direccion;
    private String zonaGeografica;
    private String clasificacion;
}