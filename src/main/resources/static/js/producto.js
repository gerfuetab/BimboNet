function guardarProducto() {

	let producto = {
		nombre: document.getElementById('nombre').value,
		descripcion: document.getElementById('descripcion').value,
		precio: parseFloat(document.getElementById('precio').value),
		stock: parseInt(document.getElementById('stock').value)
	};

	fetch('/api/productos', {
		method: 'POST',
		headers: { 'Content-Type': 'application/json' },
		body: JSON.stringify(producto)
	})
		.then(res => {
			if (!res.ok) {
				throw new Error('Error al guardar producto');
			}
			return res.json();
		})
		.then(() => {
			alert('Producto guardado correctamente');
			limpiarFormulario();
		})
		.catch(err => alert(err.message));
}

function limpiarFormulario() {
	document.getElementById('nombre').value = '';
	document.getElementById('descripcion').value = '';
	document.getElementById('precio').value = '';
	document.getElementById('stock').value = '';
}

function irVentas() {
	window.location.href = '/';
}
