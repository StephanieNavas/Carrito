const API_PRODUCTOS = '/api/productos';

document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('form-producto');
  const lista = document.getElementById('lista-productos');

  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const nombre = document.getElementById('nombre').value.trim();
    const descripcion = document.getElementById('descripcion').value.trim();
    const precio = parseFloat(document.getElementById('precio').value);
    const stock = parseInt(document.getElementById('stock').value);
    const categoria = document.getElementById('categoria').value.trim();

    if (!nombre || !descripcion || isNaN(precio) || isNaN(stock) || !categoria) {
      alert('Completa todos los campos correctamente');
      return;
    }

    const nuevoProducto = { nombre, descripcion, precio, stock, categoria };

    try {
      const res = await fetch(API_PRODUCTOS, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nuevoProducto)
      });

      if (res.ok) {
        alert('Producto agregado con éxito');
        form.reset();
        cargarProductos();
      } else {
        const error = await res.text();
        alert(`Error: ${error}`);
      }
    } catch (err) {
      alert('Error de conexión con el servidor');
      console.error(err);
    }
  });

  async function cargarProductos() {
    try {
      const res = await fetch(API_PRODUCTOS);
      const productos = await res.json();

      lista.innerHTML = '';
      productos.forEach(p => {
        const item = document.createElement('li');
        item.innerHTML = `
          <strong>${p.nombre}</strong> - ${p.descripcion}<br>
          Q${p.precio} | Stock: ${p.stock} | Categoría: ${p.categoria}
          <button data-id="${p.id}" class="btn-eliminar">Eliminar</button>
        `;
        lista.appendChild(item);
      });

      // Asignar eventos a los botones de eliminar
      document.querySelectorAll('.btn-eliminar').forEach(btn => {
        btn.addEventListener('click', async () => {
          const id = btn.getAttribute('data-id');
          if (confirm('¿Estás seguro de que deseas eliminar este producto?')) {
            try {
              const res = await fetch(`${API_PRODUCTOS}/${id}`, {
                method: 'DELETE'
              });
              if (res.ok) {
                alert('Producto eliminado');
                cargarProductos();
              } else {
                alert('No se pudo eliminar el producto');
              }
            } catch (err) {
              alert('Error de conexión al eliminar');
              console.error(err);
            }
          }
        });
      });

    } catch (err) {
      lista.innerHTML = '<li>Error al cargar productos</li>';
      console.error(err);
    }
  }

  cargarProductos();
});

