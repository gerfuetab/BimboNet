package com.bimbonet.audicionBimboNet.service.impl;

import com.bimbonet.audicionBimboNet.exception.NegocioException;
import com.bimbonet.audicionBimboNet.model.*;
import com.bimbonet.audicionBimboNet.repository.*;
import com.bimbonet.audicionBimboNet.service.CompraProveedorService;
import org.springframework.stereotype.Service;

@Service
public class CompraProveedorServiceImpl implements CompraProveedorService {
	private final ProductoRepository productoRepo;
	private final CompraProveedorRepository compraRepo;

	public CompraProveedorServiceImpl(ProductoRepository prod, CompraProveedorRepository comp) {
		this.productoRepo = prod;
		this.compraRepo = comp;
	}

	public void comprar(CompraProveedor compra) {
		Producto prod = productoRepo.findById(compra.getProductoId()).orElse(null);
		if (prod == null)
			throw new NegocioException("Producto no existe");
		prod.setStock(prod.getStock() + compra.getCantidad());
		productoRepo.save(prod);
		compraRepo.save(compra);
	}
}