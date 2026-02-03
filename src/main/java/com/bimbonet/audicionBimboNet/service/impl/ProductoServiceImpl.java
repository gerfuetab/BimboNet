package com.bimbonet.audicionBimboNet.service.impl;

import com.bimbonet.audicionBimboNet.model.Producto;
import com.bimbonet.audicionBimboNet.repository.ProductoRepository;
import com.bimbonet.audicionBimboNet.service.ProductoService;
import org.springframework.stereotype.Service;

@Service
public class ProductoServiceImpl implements ProductoService {
	private final ProductoRepository repo;

	public ProductoServiceImpl(ProductoRepository rep) {
		this.repo = rep;
	}

	public Iterable<Producto> listar() {
		return repo.findByActivoTrueAndStockGreaterThan(0);

	}

	public Iterable<Producto> listarTodo() {
		return repo.findAll();
	}

	public Producto guardar(Producto p) {
		p.setActivo(true);
		return repo.save(p);
	}

	public Producto obtener(Long id) {
		return repo.findById(id).orElse(null);
	}

	public Producto desactivarActivar(Producto p) {
		return repo.save(p);
	}
}