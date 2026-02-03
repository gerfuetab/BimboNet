package com.bimbonet.audicionBimboNet.controller;

import com.bimbonet.audicionBimboNet.model.Producto;
import com.bimbonet.audicionBimboNet.service.ProductoService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
	private final ProductoService service;

	public ProductoController(ProductoService ser) {
		this.service = ser;
	}

	@GetMapping
	public Iterable<Producto> listar() {
		return service.listar();
	}

	@GetMapping("/todos")
	public Iterable<Producto> listarTodo() {
		return service.listarTodo();
	}

	@PostMapping
	public Producto crear(@RequestBody Producto prod) {
		return service.guardar(prod);
	}

	@PatchMapping("/{id}/desactivarActivar")
	public String desactivarActivar(@PathVariable("id") Long id) {
		Producto p = service.obtener(id);
		if (p == null) {
			return "Producto no encontrado";
		}
		if (p.isActivo()) {
			p.setActivo(false);
		} else {
			p.setActivo(true);
		}
		service.desactivarActivar(p);
		return "Producto desactivado";
	}
}