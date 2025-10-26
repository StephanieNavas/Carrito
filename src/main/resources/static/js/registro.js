const API_USUARIOS = '/api/usuarios';

document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('registro-form');
  if (!form) {
    console.error('Formulario no encontrado');
    return;
  }

  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const nombre = document.getElementById('nombre').value.trim();
    const correo = document.getElementById('correo').value.trim();
    const contrasena = document.getElementById('contrasena').value;
    const rol = document.getElementById('rol').value;

    if (!nombre || !correo || !contrasena || !rol) {
      alert('Completa todos los campos');
      return;
    }

    const nuevoUsuario = { nombre, correo, contrasena, rol };

    try {
      const res = await fetch(API_USUARIOS, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(nuevoUsuario)
      });

      if (res.ok) {
        alert('Usuario registrado con éxito');
        window.location.href = 'login.html';
      } else {
        const error = await res.text();
        alert(`Error: ${error || 'No se pudo registrar el usuario'}`);
      }
    } catch (err) {
      alert('Error de conexión con el servidor');
      console.error(err);
    }
  });
});