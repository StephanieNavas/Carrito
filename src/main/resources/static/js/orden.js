const API_PRODUCTOS = '/api/productos';
const API_ORDENES = '/api/ordenes';
const API_DETALLES = '/api/detalles';

let productos = [];
let detalleOrden = [];

document.addEventListener('DOMContentLoaded', () => {
  cargarProductos();

  const formAgregar = document.getElementById('form-agregar-producto');
  const finalizarBtn = document.getElementById('finalizar-compra');

  if (!formAgregar || !finalizarBtn) {
    alert('Formulario o botón no encontrado');
    return;
  }

  formAgregar.addEventListener('submit', (e) => {
    e.preventDefault();

    const productoId = parseInt(document.getElementById('producto-id')?.value);
    const cantidad = parseInt(document.getElementById('cantidad')?.value);
    const producto = productos.find(p => p.id === productoId);

    if (!producto || isNaN(cantidad) || cantidad < 1) {
      alert('Datos inválidos');
      return;
    }

    const existente = detalleOrden.find(d => d.productoId === productoId);
    if (existente) {
      existente.cantidad += cantidad;
      existente.subtotal = existente.cantidad * existente.precio;
    } else {
      detalleOrden.push({
        productoId,
        nombre: producto.nombre,
        precio: producto.precio,
        cantidad,
        subtotal: cantidad * producto.precio
      });
    }

    formAgregar.reset();
    renderizarDetalle();
  });

  finalizarBtn.addEventListener('click', async () => {
    const usuarioId = parseInt(document.getElementById('usuario-id')?.value);
    if (isNaN(usuarioId)) {
      alert('ID de usuario inválido');
      return;
    }

    if (detalleOrden.length === 0) {
      alert('Agrega al menos un producto');
      return;
    }

    const total = detalleOrden.reduce((sum, d) => sum + d.subtotal, 0);
    const fecha = new Date().toISOString().split('T')[0];

    try {
      const resOrden = await fetch(API_ORDENES, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
          usuario: { id: usuarioId }, // ✅ Enviar como objeto
          fecha_creacion: fecha,
          total,
          numero: `ORD-${Date.now()}`,
          fecha_recibida: null
        })
      });

      if (!resOrden.ok) throw new Error('Error al crear orden');

      const orden = await resOrden.json();

      for (const item of detalleOrden) {
        await fetch(API_DETALLES, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify({
            orden_id: orden.id,
            producto_id: item.productoId,
            cantidad: item.cantidad,
            subtotal: item.subtotal,
            precio: item.precio
          })
        });
      }

      alert('Orden registrada con éxito');
      detalleOrden = [];
      renderizarDetalle();
    } catch (err) {
      alert('Error al registrar la orden');
      console.error(err);
    }
  });
});

async function cargarProductos() {
  try {
    const res = await fetch(API_PRODUCTOS);
    if (!res.ok) throw new Error('Error al obtener productos');

    productos = await res.json();
    const select = document.getElementById('producto-id');
    if (!select) {
      alert('Elemento select no encontrado');
      return;
    }

    select.innerHTML = '';
    productos.forEach(p => {
      const option = document.createElement('option');
      option.value = p.id;
      option.textContent = `${p.nombre} - Q${p.precio}`;
      select.appendChild(option);
    });
  } catch (err) {
    alert('Error al cargar productos');
    console.error(err);
  }
}

function renderizarDetalle() {
  const tabla = document.getElementById('detalle-tabla');
  if (!tabla) {
    alert('Tabla de detalle no encontrada');
    return;
  }

  tabla.innerHTML = '';
  detalleOrden.forEach((item, index) => {
    const fila = document.createElement('tr');
    fila.innerHTML = `
      <td>${item.nombre}</td>
      <td>Q${item.precio}</td>
      <td>${item.cantidad}</td>
      <td>Q${item.subtotal}</td>
      <td><button onclick="eliminarDetalle(${index})">Eliminar</button></td>
    `;
    tabla.appendChild(fila);
  });

  const total = detalleOrden.reduce((sum, d) => sum + d.subtotal, 0);
  const totalEl = document.getElementById('total-orden');
  if (totalEl) {
    totalEl.innerText = total.toFixed(2);
  }
}

function eliminarDetalle(index) {
  detalleOrden.splice(index, 1);
  renderizarDetalle();
}

