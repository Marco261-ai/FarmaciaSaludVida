package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "clientes")
public class ClienteEntity {

    @Id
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