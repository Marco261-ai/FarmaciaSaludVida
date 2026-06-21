package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "farmacias")
public class FarmaciaEntity {

    @Id
    private int idFarmacia;
    private String nombre;
    private String direccion;
    private String zonaGeografica;
    private String telefono;
    private boolean estado;
}