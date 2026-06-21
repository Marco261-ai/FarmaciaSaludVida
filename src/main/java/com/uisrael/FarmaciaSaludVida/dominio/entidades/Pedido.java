package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class Pedido {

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