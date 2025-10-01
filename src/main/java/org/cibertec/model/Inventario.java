package org.cibertec.model;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name="inventario")

public class Inventario implements Serializable {
	private static final long serialVersionUID = 1L;
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="nro_inventario")
	private int nroInventario;
	
	@Column(name="fecha")
	private LocalDate fecha = LocalDate.now();
	
	@Column(name="id_prod")
	private  int idProd;
	
	@Column(name="costo_ingreso")
	private double costIngreso;
	
	@Column(name="motivo_ingreso", nullable = false, length = 150)
	private String motIngreso;
	
	 @Transient
	 private int estado;
	 
	 public int getNroInventario() {
	        return nroInventario;
	    }

	    public void setNroInventario(int nroInventario) {
	        this.nroInventario = nroInventario;
	    }

	    public LocalDate getFecha() {
	        return fecha;
	    }

	    public void setFecha(LocalDate fecha) {
	        this.fecha = fecha;
	    }

	    public int getIdProd() {
	        return idProd;
	    }

	    public void setIdProd(int idProd) {
	        this.idProd = idProd;
	    }

	    public double getCostIngreso() {
	        return costIngreso;
	    }

	    public void setCostIngreso(double costIngreso) {
	        this.costIngreso = costIngreso;
	    }

	    public String getMotIngreso() {
	        return motIngreso;
	    }

	    public void setMotIngreso(String motIngreso) {
	        this.motIngreso = motIngreso;
	    }

	    public int getEstado() {
	        return estado;
	    }

	    public void setEstado(int estado) {
	        this.estado = estado;
	    }

		
}
