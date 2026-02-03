let carrito = [];

window.onload = cargarProductos;

function irMenu() {
    window.location.href = '/';
}

function cargarProductos() {
    fetch('/api/productos')
        .then(r => r.json())
        .then(data => {
            let tabla = document.getElementById('tablaProductos');
            tabla.innerHTML = '';
            data.forEach(p => {
                let fila = document.createElement('tr');
                fila.innerHTML = `
                    <td>${p.nombre}</td>
                    <td>$${p.precio}</td>
                    <td>${p.stock}</td>
                    <td>
					<button onclick="agregar(${p.id}, '${p.nombre}', ${p.stock})">
					    Agregar
					</button>
                    </td>
                `;
                tabla.appendChild(fila);
            });
        });
}

function agregar(id, nombre, stockDisponible) {

    let item = carrito.find(i => i.productoId === id);

    if (!item) {
        if (carrito.length >= 5) {
            alert('Solo se permiten 5 productos distintos');
            return;
        }
        carrito.push({
            productoId: id,
            nombre: nombre,
            cantidad: 1,
            stock: stockDisponible
        });
    } else {
        if (item.cantidad + 1 > item.stock) {
            alert('No hay stock suficiente para este producto');
            return;
        }
        item.cantidad++;
    }

    renderCarrito();
}

function quitar(id) {
    carrito = carrito.filter(i => i.productoId !== id);
    renderCarrito();
}

function renderCarrito() {
    let tabla = document.getElementById('tablaCarrito');
    tabla.innerHTML = '';
    carrito.forEach(i => {
        let fila = document.createElement('tr');
        fila.innerHTML = `
            <td>${i.nombre}</td>
            <td>${i.cantidad}</td>
            <td><button onclick="quitar(${i.productoId})">Quitar</button></td>
        `;
        tabla.appendChild(fila);
    });
}

function comprar() {
    if (carrito.length === 0) {
        alert('Carrito vacío');
        return;
    }

    let payload = carrito.map(i => ({
        productoId: i.productoId,
        cantidad: i.cantidad
    }));

    fetch('/api/ventas', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload)
    })
    .then(r => {
        if (!r.ok) return r.text().then(t => { throw new Error(t); });
        return r.text();
    })
    .then(msg => {
        alert(msg);
        carrito = [];
        renderCarrito();
        cargarProductos();
    })
    .catch(err => alert(err.message));
}
