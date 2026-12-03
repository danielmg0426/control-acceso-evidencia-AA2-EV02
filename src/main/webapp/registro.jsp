<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registro de Colaborador</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; background-color: #f9f9f9; }
        form { max-width: 400px; margin: auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px #ccc; }
        label { display: block; margin-top: 10px; font-weight: bold; }
        input { width: 100%; padding: 8px; margin-top: 5px; border: 1px solid #ccc; border-radius: 4px; }
        button { margin-top: 15px; padding: 10px; width: 100%; background-color: #2e7d32; color: white; border: none; border-radius: 4px; cursor: pointer; }
        button:hover { background-color: #1b5e20; }
        .error { color: red; font-size: 12px; }
    </style>
</head>
<body>
    <h1 style="text-align:center;">Formulario de Registro</h1>
    <form action="RegistrarColaboradorServlet" method="post">
        <label>Nombre</label>
        <input type="text" name="nombre" required minlength="2" maxlength="50" 
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras y espacios, entre 2 y 50 caracteres">

        <label>Apellido</label>
        <input type="text" name="apellido" required minlength="2" maxlength="50" 
               pattern="[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
               title="Solo letras y espacios, entre 2 y 50 caracteres">

        <label>Cargo del colaborador</label>
        <input type="text" name="cargo" required minlength="2" maxlength="50">

        <label>Horario (Inicio)</label>
        <input type="time" name="horario_inicio" required>

        <label>Horario (Fin)</label>
        <input type="time" name="horario_fin" required>

        <label>Teléfono</label>
        <input type="tel" name="telefono" required pattern="[0-9]{10}" 
               title="Debe contener exactamente 10 dígitos numéricos">

        <label>Correo electrónico</label>
        <input type="email" name="correo_electronico" required 
               title="Formato válido: usuario@dominio.com">

        <button type="submit">Registrar Usuario</button>
    </form>
</body>
</html>
