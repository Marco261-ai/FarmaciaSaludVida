package com.uisrael.FarmaciaSaludVida.infraestructura.persistencia.jpa;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoEntity {

    @Id
    private int idPedido;
    private int idCliente;
    private int idFarmacia;
    private int idUsuario;
    private LocalDateTime fechaPedido;
    private String estadoPedido;
    private BigDecimal total;
    private String direccionEntrega;
    private String zonaEntrega;
    private String vehiculoAsignado;
    private String repartidorAsignado;
    private LocalDateTime fechaEntrega;
}