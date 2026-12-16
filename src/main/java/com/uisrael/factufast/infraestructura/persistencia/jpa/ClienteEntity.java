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
public class ClienteEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idCliente;
	@Column(length = 2)
	private String tipoIdentificacion;
	@Column(length = 20)
	private String identificacion;
	@Column(length = 300)
	private String razonSocial;
	@Column(length = 300)
	private String direccion;
	@Column(length = 150)
	private String correo;
	@Column(length = 20)
	private String telefono;
	private boolean activo;

}
