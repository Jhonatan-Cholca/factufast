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
public class ProductoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idProducto;
	@Column(length = 25)
	private String codigoPrincipal;
	@Column(length = 300)
	private String descripcion;
	@Column(precision = 12, scale = 4)
	private BigDecimal precioUnitario;
	private boolean activo;

}
