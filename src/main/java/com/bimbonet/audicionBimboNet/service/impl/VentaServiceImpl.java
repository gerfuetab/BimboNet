package com.bimbonet.audicionBimboNet.service.impl;

import com.bimbonet.audicionBimboNet.exception.NegocioException;
import com.bimbonet.audicionBimboNet.model.*;
import com.bimbonet.audicionBimboNet.repository.*;
import com.bimbonet.audicionBimboNet.service.VentaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;

import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

	private final ProductoRepository productoRepo;
	private final VentaRepository ventaRepo;
	private final DetalleVentaRepository detalleRepo;

	public VentaServiceImpl(ProductoRepository prod, VentaRepository ven, DetalleVentaRepository det) {
		this.productoRepo = prod;
		this.ventaRepo = ven;
		this.detalleRepo = det;
	}

	@Transactional
	public void vender(List<DetalleVenta> detalles) {

		if (detalles == null || detalles.isEmpty()) {
			throw new NegocioException("No hay productos para vender");
		}

		if (detalles.size() > 5) {
			throw new NegocioException("Maximo 5 productos distintos por venta");
		}

		double totalVenta = 0;
		int numeroProductos = 0;

		Venta venta = new Venta();
		venta.setTotal(0.0);
		venta.setNumeroProductos(0);
		venta.setFechaHora(LocalDateTime.now());

		venta = ventaRepo.save(venta);

		for (DetalleVenta det : detalles) {
			Producto p = productoRepo.findById(det.getProductoId()).orElse(null);
			if (p == null) {
				throw new NegocioException("Producto no existe");
			}
			if (p.getStock() < det.getCantidad()) {
				throw new NegocioException("Stock insuficiente para el producto: " + p.getNombre());
			}
			double subtotal = p.getPrecio() * det.getCantidad();
			totalVenta += subtotal;
			numeroProductos += det.getCantidad();
			p.setStock(p.getStock() - det.getCantidad());
			productoRepo.save(p);
			det.setPrecio(p.getPrecio());
			det.setVenta(venta);
			detalleRepo.save(det);
		}

		venta.setTotal(totalVenta);
		venta.setNumeroProductos(numeroProductos);
		ventaRepo.save(venta);
	}

}
