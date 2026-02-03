package com.bimbonet.audicionBimboNet.controller;

import com.bimbonet.audicionBimboNet.model.DetalleVenta;
import com.bimbonet.audicionBimboNet.service.VentaService;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
	private final VentaService service;
	private static final Logger log =
	        LogManager.getLogger(VentaController.class);
	public VentaController(VentaService venser) {
		this.service = venser;
	}

	@PostMapping
	public String vender(@RequestBody List<DetalleVenta> detalles) {
		log.info("Iniciando venta");
		service.vender(detalles);
		log.info("Termina venta");
		return "Venta realizada";
	}
}