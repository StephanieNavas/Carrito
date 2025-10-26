const API_USUARIOS = '/api/usuarios';

document.addEventListener('DOMContentLoaded', () => {
  const form = document.getElementById('login-form');
  if (!form) {
    console.error('Formulario de login no encontrado');
    return;
  }

  form.addEventListener('submit', async (e) => {
    e.preventDefault();

    const correo = document.getElementById('correo').value.trim();
    const contrasena = document.getElementById('contrasena').value;

    if (!correo || !contrasena) {
      alert('Completa todos los campos');
      return;
    }

    try {
      const res = await fetch(API_USUARIOS);
      if (!res.ok) {
        alert('Error al obtener usuarios');
        return;
      }

      const usuarios = await res.json();
      const usuario = usuarios.find(u => u.correo === correo && u.contrasena === contrasena);

      if (usuario) {
        localStorage.setItem('usuarioId', usuario.id);
        localStorage.setItem('usuarioRol', usuario.rol);
        localStorage.setItem('usuarioNombre', usuario.nombre);

        alert(`Bienvenido, ${usuario.nombre}`);

        // Redirección según rol
        if (usuario.rol.toLowerCase() === 'admin') {
          window.location.href = 'productos.html';
        } else {
          window.location.href = 'orden.html';
        }
      } else {
        alert('Correo o contraseña incorrectos');
      }
    } catch (err) {
      alert('Error de conexión con el servidor');
      console.error(err);
    }
  });
});
