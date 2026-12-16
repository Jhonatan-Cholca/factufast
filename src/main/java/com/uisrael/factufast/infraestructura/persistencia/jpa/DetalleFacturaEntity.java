package com.uisrael.factufast.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class DetalleFacturaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idDetalle;
	private int numeroLinea;
	@Column(precision = 12, scale = 4)
	private BigDecimal cantidad;
	@Column(precision = 12, scale = 4)
	private BigDecimal precioUnitario;
	@Column(precision = 12, scale = 2)
	private BigDecimal descuento;
	@Column(precision = 12, scale = 2)
	private BigDecimal subtotal;
	@Column(precision = 12, scale = 2)
	private BigDecimal valorIva;

}
