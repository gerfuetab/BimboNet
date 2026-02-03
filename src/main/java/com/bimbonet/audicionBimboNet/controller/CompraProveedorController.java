package com.bimbonet.audicionBimboNet.controller;

import com.bimbonet.audicionBimboNet.model.CompraProveedor;
import com.bimbonet.audicionBimboNet.service.CompraProveedorService;
import org.springframework.web.bind.annotation.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
@RequestMapping("/api/compras-proveedor")
public class CompraProveedorController {
	private static final Logger log =
	        LogManager.getLogger(CompraProveedorController.class);
	private final CompraProveedorService service;

	public CompraProveedorController(CompraProveedorService ser) {
		this.service = ser;
	}

	@PostMapping
	public String comprar(@RequestBody CompraProveedor comp) {
		log.info("Iniciando compra");
		service.comprar(comp);
		log.info("Termina compra");
		return "Compra registrada";
	}
}