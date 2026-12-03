
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Registro de Colaborador</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
            background-color: #f9f9f9;
        }

        form {
            max-width: 400px;
            margin: auto;
            background: white;
            padding: 20px;
            border-radius: 8px;
            box-shadow: 0 0 10px #ccc;
        }

        label {
            display: block;
            margin-top: 10px;
            font-weight: bold;
        }

        input {
            width: 100%;
            padding: 8px;
            margin-top: 5px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }

        button {
            margin-top: 15px;
            padding: 10px;
            width: 100%;
            background-color: #2e7d32;
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
        }

        button:hover {
            background-color: #1b5e20;
        }

        #resultado {
            max-width: 400px;
            margin: 15px auto;
            text-align: center;
            font-weight: bold;
        }

        .exito {
            color: green;
        }

        .error {
            color: red;
        }
    </style>
</head>

<body>

    <h1 style="text-align:center;">Formulario de Registro</h1>

    <form id="formRegistro">

        <label for="nombre">Nombre</label>
        <input type="text" id="nombre" name="nombre"
               required minlength="2" maxlength="50"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras y espacios, entre 2 y 50 caracteres">

        <label for="apellido">Apellido</label>
        <input type="text" id="apellido" name="apellido"
               required minlength="2" maxlength="50"
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras y espacios, entre 2 y 50 caracteres">

        <label for="cargo">Cargo del colaborador</label>
        <input type="text" id="cargo" name="cargo"
               required minlength="2" maxlength="50">

        <label for="horario_inicio">Horario (Inicio)</label>
        <input type="time" id="horario_inicio"
               name="horario_inicio" required>

        <label for="horario_fin">Horario (Fin)</label>
        <input type="time" id="horario_fin"
               name="horario_fin" required>

        <label for="telefono">Teléfono</label>
        <input type="tel" id="telefono" name="telefono"
               required pattern="[0-9]{10}"
               title="Debe contener exactamente 10 dígitos numéricos">

        <label for="correo_electronico">Correo electrónico</label>
        <input type="email" id="correo_electronico"
               name="correo_electronico" required
               title="Formato válido: usuario@dominio.com">

        <button type="submit">Registrar Usuario</button>

    </form>

    <div id="resultado"></div>

    <script>

        const formulario = document.getElementById("formRegistro");
        const resultado = document.getElementById("resultado");

        formulario.addEventListener("submit", async function(event) {

            event.preventDefault();

            resultado.textContent = "Registrando colaborador...";
            resultado.className = "";

            const datos = new URLSearchParams(
                new FormData(formulario)
            );

            try {

                const respuesta = await fetch(
                    "<escape>${pageContext.request.contextPath}</escape>/RegistrarColaboradorServlet",
                    {
                        method: "POST",
                        headers: {
                            "Content-Type": "application/x-www-form-urlencoded"
                        },
                        body: datos
                    }
                );

                const respuestaJSON = await respuesta.json();

                if (respuesta.ok) {

                    resultado.textContent =
                        respuestaJSON.mensaje || "Colaborador registrado correctamente.";

                    resultado.className = "exito";

                    formulario.reset();

                } else {

                    resultado.textContent =
                        respuestaJSON.error || respuestaJSON.mensaje ||
                        "No fue posible registrar el colaborador.";

                    resultado.className = "error";
                }

            } catch (error) {

                resultado.textContent =
                    "Error de comunicación con el servidor.";

                resultado.className = "error";

                console.error(error);
            }

        });

    </script>

</body>
</html>
