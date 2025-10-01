package org.cibertec.model;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="productos")
public class Categoria implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="id_cate")
	private int idCate;
	
	@Column(name="descripcion", nullable = false, length = 100)
	private String descripcion ;
	
	@Enumerated(EnumType.STRING)
	@Column(name="frecuencia_compra", nullable = false, length = 20)
	private FrecuenciaCompra frecCompra ;
}
