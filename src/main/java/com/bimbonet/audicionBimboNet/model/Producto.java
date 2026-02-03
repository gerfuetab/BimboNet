package com.bimbonet.audicionBimboNet.model;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class Producto {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String nombre;
	private String descripcion;
	private double precio;
	private int stock;
	private boolean activo;

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String n) {
		this.nombre = n;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String d) {
		this.descripcion = d;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double p) {
		this.precio = p;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int s) {
		this.stock = s;
	}

	public boolean isActivo() {
		return activo;
	}

	public void setActivo(boolean a) {
		this.activo = a;
	}
}