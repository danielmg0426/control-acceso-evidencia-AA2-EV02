
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel del Administrador</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

    <header>
        <h1>Panel del Administrador</h1>
        <img src="img/logo.png" alt="Logo de la marca" class="logo">
    </header>

    <section class="admin-panel">

        <h2>Funcionalidades disponibles</h2>

        <ul>
            <li>
                📊
                <a href="reporte.jsp" class="link-funcionalidad">
                    Ver reportes de accesos
                </a>
            </li>

            <li>
                📋
                <a href="registro.jsp" class="link-funcionalidad">
                    Registrar colaborador
                </a>
            </li>

            <li>
                👥
                <a href="listarColaboradores" class="link-funcionalidad">
                    Consultar colaboradores
                </a>
            </li>

            <li>
                🔒
                <a href="#" class="link-funcionalidad">
                    Configurar seguridad
                </a>
            </li>

            <li>
                ⚙️
                <a href="#" class="link-funcionalidad">
                    Ajustes del sistema
                </a>
            </li>

            <li>
                🚪
                <a href="index.jsp" class="link-funcionalidad">
                    Cerrar sesión
                </a>
            </li>
        </ul>

    </section>

</body>
</html>
