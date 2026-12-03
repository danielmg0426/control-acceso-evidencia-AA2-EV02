
// ======================================
// PANEL USUARIO BIOMÉTRICO
// ======================================

const lector = document.getElementById("lector");

if (lector) {

    lector.addEventListener("click", function() {

        mostrarModal(
            "Lector biométrico",
            "La función de lectura de huella está pendiente de integración con el dispositivo biométrico."
        );

    });

}


// ======================================
// FUNCIÓN PARA MOSTRAR EL MODAL
// ======================================

function mostrarModal(titulo, mensaje) {

    const modal = document.getElementById("modal");
    const tituloModal = document.getElementById("tituloModal");
    const mensajeModal = document.getElementById("mensajeModal");
    const fechaHora = document.getElementById("fechaHora");
    const cerrar = document.getElementById("cerrar");

    if (!modal) {
        return;
    }

    tituloModal.textContent = titulo;
    mensajeModal.textContent = mensaje;
    fechaHora.textContent = new Date().toLocaleString();

    modal.style.display = "block";

    if (cerrar) {

        cerrar.onclick = function() {
            modal.style.display = "none";
        };

    }

    window.onclick = function(event) {

        if (event.target === modal) {
            modal.style.display = "none";
        }

    };

}
