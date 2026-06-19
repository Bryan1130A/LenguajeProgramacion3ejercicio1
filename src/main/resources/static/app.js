const API = 'http://localhost:8080/api/productos';

async function cargarProductos() {
    const response = await fetch(API);
    const datos = await response.json();

    document.getElementById('msg-lista').textContent =
        JSON.stringify(datos, null, 2);
}

async function buscarPorId() {
    const id = document.getElementById('buscar-id').value;

    const response = await fetch(`${API}/${id}`);
    const datos = await response.json();

    document.getElementById('msg-buscar').textContent =
        JSON.stringify(datos, null, 2);
}

async function crear() {
    const producto = {
        nombre: document.getElementById('nombre').value,
        categoria: document.getElementById('categoria').value,
        descripcion: document.getElementById('descripcion').value,
        precio: parseFloat(document.getElementById('precio').value),
        stock: parseInt(document.getElementById('stock').value)
    };

    const response = await fetch(API, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(producto)
    });

    const datos = await response.json();

    document.getElementById('msg-crear').textContent =
        JSON.stringify(datos, null, 2);

    cargarProductos();
}

async function actualizar() {
    const id = document.getElementById('upd-id').value;

    const producto = {
        nombre: document.getElementById('upd-nombre').value,
        categoria: document.getElementById('upd-categoria').value,
        descripcion: document.getElementById('upd-descripcion').value,
        precio: parseFloat(document.getElementById('upd-precio').value),
        stock: parseInt(document.getElementById('upd-stock').value)
    };

    const response = await fetch(`${API}/${id}`, {
        method: 'PUT',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(producto)
    });

    const datos = await response.json();

    document.getElementById('msg-actualizar').textContent =
        JSON.stringify(datos, null, 2);

    cargarProductos();
}

async function eliminar() {
    const id = document.getElementById('eliminar-id').value;

    await fetch(`${API}/${id}`, {
        method: 'DELETE'
    });

    document.getElementById('msg-eliminar').textContent =
        'Producto eliminado correctamente';

    cargarProductos();
}