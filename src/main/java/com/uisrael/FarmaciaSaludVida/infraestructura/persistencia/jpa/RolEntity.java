package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "roles")
public class RolEntity {

    @Id
    private int idRol;
    private String nombreRol;
    private String descripcion;
}