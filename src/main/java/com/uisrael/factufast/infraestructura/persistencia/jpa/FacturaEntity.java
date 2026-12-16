package com.uisrael.factufast.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class FacturaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long idFactura;
	private Integer secuencial;
	@Column(length = 49)
	private String claveAcceso;
	private LocalDate fechaEmision;
	@Column(precision = 12, scale = 2)
	private BigDecimal subtotalSinImpuestos;
	@Column(precision = 12, scale = 2)
	private BigDecimal totalDescuento;
	@Column(precision = 12, scale = 2)
	private BigDecimal totalIva;
	@Column(precision = 12, scale = 2)
	private BigDecimal importeTotal;
	@Column(length = 10)
	private String estado;
	@Column(length = 49)
	private String numeroAutorizacion;
	private LocalDateTime fechaAutorizacion;

}
