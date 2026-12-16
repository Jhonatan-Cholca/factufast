package com.uisrael.factufast.infraestructura.persistencia.jpa;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class EmpresaEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idEmpresa;
	@Column(length = 13)
	private String ruc;
	@Column(length = 300)
	private String razonSocial;
	@Column(length = 300)
	private String nombreComercial;
	@Column(length = 300)
	private String direccionMatriz;
	private boolean obligadoContabilidad;
	private int ambiente;

}
