package com.bimbonet.audicionBimboNet.service;

import com.bimbonet.audicionBimboNet.model.DetalleVenta;
import java.util.List;

public interface VentaService {
	void vender(List<DetalleVenta> detalles);
}