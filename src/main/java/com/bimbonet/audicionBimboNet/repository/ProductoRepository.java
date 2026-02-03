package com.bimbonet.audicionBimboNet.repository;

import com.bimbonet.audicionBimboNet.model.Producto;
import org.springframework.data.repository.CrudRepository;
import java.util.List;

public interface ProductoRepository extends CrudRepository<Producto, Long> {
	
	Iterable<Producto> findByActivoTrueAndStockGreaterThan(int stock);

	List<Producto> findAll();
}