package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "laboratorios")
public class LaboratorioEntity {

    @Id
    private int idLaboratorio;
    private String nombreLaboratorio;
    private String ruc;
    private String telefono;
    private String correo;
    private String direccion;
}