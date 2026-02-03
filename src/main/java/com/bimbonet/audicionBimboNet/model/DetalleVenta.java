package com.bimbonet.audicionBimboNet.model;

import jakarta.persistence.*;

@Entity
@Table(name = "detalle_venta")
public class DetalleVenta {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long productoId;
	private int cantidad;
	private double precio;
	@ManyToOne
	private Venta venta;

	public Long getProductoId() {
		return productoId;
	}

	public void setProductoId(Long p) {
		this.productoId = p;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int c) {
		this.cantidad = c;
	}

	public void setPrecio(double p) {
		this.precio = p;
	}

	public void setVenta(Venta v) {
		this.venta = v;
	}
}