<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <title>Sistema de Control de Acceso Biométrico</title>
  <link rel="stylesheet" href="style.css">
</head>
<body>
  <header>
    <h1>Sistema de Control de Acceso Biométrico</h1>
    <img src="img/logo.png" alt="Logo de la marca" class="logo">
  </header>

  <!-- Panel Administrador -->
  <section class="login-panel">
    <h2>Ingresar como Administrador</h2>
    <form action="login" method="post">
      <label for="usuario">Usuario:</label>
      <input type="text" id="usuario" name="usuario" required>

      <label for="clave">Contraseña:</label>
      <input type="password" id="clave" name="clave" required>

      <button type="submit">Validar acceso</button>
    </form>
    <div id="resultadoAdmin"></div>
  </section>

  <!-- Panel Usuario con lector biométrico -->
  <section class="login-panel">
    <h2>Ingresar como Usuario</h2>
    <div class="biometrico" id="lector">
      <p>Coloque su dedo en el lector biométrico</p>
      <div class="huella"></div>
    </div>
    <div id="resultadoUsuario"></div>
  </section>

  <!-- Modal emergente -->
  <div id="modal" class="modal">
    <div class="modal-content">
      <span id="cerrar" class="close">&times;</span>
      <h2 id="tituloModal"></h2>
      <p id="mensajeModal"></p>
      <p id="fechaHora"></p>
    </div>
  </div>

  <script src="script.js"></script>
</body>
</html>
