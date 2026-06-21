package com.uisrael.FarmaciaSaludVida.dominio.entidades;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class DetallePedido {

    private int idDetalle;
    private int idPedido;
    private int idProducto;
    private int cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;
}