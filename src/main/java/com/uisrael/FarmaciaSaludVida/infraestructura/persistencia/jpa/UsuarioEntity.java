package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usuarios")
public class UsuarioEntity {

    @Id
    private int idUsuario;
    private int idRol;
    private int idFarmacia;
    private String nombre;
    private String correo;
    private String usuario;
    private String contrasena;
    private boolean estado;
}