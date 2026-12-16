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
public class UsuarioEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int idUsuario;
	@Column(length = 150)
	private String nombres;
	@Column(length = 150)
	private String correo;
	@Column(length = 255)
	private String claveHash;
	@Column(length = 15)
	private String rol;
	private boolean activo;

}
