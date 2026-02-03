window.onload = cargarProductos;

function irMenu() {
	window.location.href = '/';
}

function cargarProductos() {
	fetch('/api/productos/todos')
		.then(r => r.json())
		.then(data => {
			let tabla = document.getElementById('tablaProductos');
			tabla.innerHTML = '';
			data.forEach(p => {
				let fila = document.createElement('tr');
				fila.innerHTML = `
                    <td>${p.nombre}</td>
					<td>${p.activo ? 'SI' : 'NO'}</td>
                    <td>${p.stock}</td>
                    <td>
                        <input type="number" id="cant_${p.id}" value="1" min="1">
                    </td>
                    <td>
                        <button onclick="comprarProveedor(${p.id})">
                            Comprar
                        </button>
                    </td>
                    <td>
                        <button onclick="desactivar(${p.id})">
                            Desactivar
                        </button>
                    </td>
                `;
				tabla.appendChild(fila);
			});
		});
}

function comprarProveedor(idProducto) {
	let cantidad = document.getElementById('cant_' + idProducto).value;

	let payload = {
		productoId: idProducto,
		cantidad: parseInt(cantidad)
	};

	fetch('/api/compras-proveedor', {
		method: 'POST',
		headers: { 'Content-Type': 'application/json' },
		body: JSON.stringify(payload)
	})
		.then(r => {
			if (!r.ok) throw new Error('Error al comprar');
			return r.text();
		})
		.then(msg => {
			alert(msg);
			cargarProductos();
		})
		.catch(err => alert(err.message));
}

/*
 * Desactivar producto
 * (Se hace con un PATCH simple)
 */
function desactivar(idProducto) {

	fetch('/api/productos/' + idProducto + '/desactivarActivar', {
		method: 'PATCH'
	})
		.then(r => {
			if (!r.ok) throw new Error('Error al desactivar');
			return r.text();
		})
		.then(msg => {
			alert(msg);
			cargarProductos();
		})
		.catch(err => alert(err.message));
}
