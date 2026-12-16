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
public class TarifaIvaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idTarifaIva;
	@Column(length = 4)
	private String codigoSri;
	@Column(length = 50)
	private String descripcion;
	@Column(precision = 5, scale = 2)
	private BigDecimal porcentaje;
	private boolean vigente;

}
