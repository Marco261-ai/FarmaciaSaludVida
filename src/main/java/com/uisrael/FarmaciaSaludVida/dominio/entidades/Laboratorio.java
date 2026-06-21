package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import lombok.Data;

@Data
public class Laboratorio {

    private int idLaboratorio;
    private String nombreLaboratorio;
    private String ruc;
    private String telefono;
    private String correo;
    private String direccion;
}