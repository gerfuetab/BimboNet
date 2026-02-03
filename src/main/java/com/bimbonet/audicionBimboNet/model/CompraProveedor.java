package com.bimbonet.audicionBimboNet.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "compra_proveedor")
public class CompraProveedor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long productoId;
	private int cantidad;
	private LocalDateTime fecha = LocalDateTime.now();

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
}