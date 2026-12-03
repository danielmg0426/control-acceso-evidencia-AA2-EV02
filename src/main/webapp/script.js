// ==============================
// PANEL ADMINISTRADOR
// ==============================

const adminForm = document.getElementById("adminForm");
const resultadoAdmin = document.getElementById("resultadoAdmin");

if (adminForm) {
  adminForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const usuario = document.getElementById("usuario").value.trim();
    const clave = document.getElementById("clave").value.trim();

    if (usuario === "" || clave === "") {
      resultadoAdmin.textContent = "Por favor complete todos los campos.";
      resultadoAdmin.style.color = "red";
      return;
    }

    if (usuario === "admin" && clave === "1234") {
      window.location.href = "admin.html";
    } else {
      mostrarModal(
        "Acceso denegado",
        "Credenciales incorrectas"
      );
    }
  });
}

// ==============================
// PANEL USUARIO BIOMÉTRICO
// ==============================

const lector = document.getElementById("lector");

if (lector) {
  lector.addEventListener("click", () => {
    mostrarModal(
      "Acceso permitido",
      "Huella digital detectada. Bienvenido Usuario."
    );
  });
}

// ==============================
// FUNCIÓN MODAL
// ==============================

function mostrarModal(titulo, mensaje) {
  const modal = document.getElementById("modal");
  const tituloModal = document.getElementById("tituloModal");
  const mensajeModal = document.getElementById("mensajeModal");
  const fechaHora = document.getElementById("fechaHora");
  const cerrar = document.getElementById("cerrar");

  if (!modal) return;

  tituloModal.textContent = titulo;
  mensajeModal.textContent = mensaje;
  fechaHora.textContent = new Date().toLocaleString();

  modal.style.display = "block";

  cerrar.onclick = () => {
    modal.style.display = "none";
  };

  window.onclick = (event) => {
    if (event.target === modal) {
      modal.style.display = "none";
    }
  };
}