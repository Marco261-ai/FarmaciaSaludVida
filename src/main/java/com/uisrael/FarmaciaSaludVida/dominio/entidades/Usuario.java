package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import lombok.Data;

@Data
public class Usuario {

    private int idUsuario;
    private int idRol;
    private int idFarmacia;
    private String nombre;
    private String correo;
    private String usuario;
    private String contrasena;
    private boolean estado;
}