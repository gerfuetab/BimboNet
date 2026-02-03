package com.bimbonet.audicionBimboNet.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Venta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Double total;

	private Integer numeroProductos;

	private LocalDateTime fechaHora;


	public Long getId() {
		return id;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public Integer getNumeroProductos() {
		return numeroProductos;
	}

	public void setNumeroProductos(Integer numeroProductos) {
		this.numeroProductos = numeroProductos;
	}

	public LocalDateTime getFechaHora() {
		return fechaHora;
	}

	public void setFechaHora(LocalDateTime fechaHora) {
		this.fechaHora = fechaHora;
	}
}
