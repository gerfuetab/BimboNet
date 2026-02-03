package com.bimbonet.audicionBimboNet.service;

import com.bimbonet.audicionBimboNet.model.Producto;

public interface ProductoService {

	Iterable<Producto> listar();

	Iterable<Producto> listarTodo();

	Producto guardar(Producto p);

	Producto desactivarActivar(Producto p);

	Producto obtener(Long id);
}