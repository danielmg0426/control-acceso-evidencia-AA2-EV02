<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="com.sena.controlacceso.modelo.Colaborador" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Lista de Colaboradores</title>
</head>
<body>

<h2>Colaboradores registrados</h2>

<table border="1">

    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Apellido</th>
        <th>Rol</th>
        <th>Teléfono</th>
        <th>Correo</th>
        <th>Estado</th>
        <th>Horario</th>
    </tr>

<%
List<Colaborador> lista =
(List<Colaborador>) request.getAttribute("colaboradores");

if(lista != null){

    for(Colaborador col : lista){
%>

    <tr>
        <td><%= col.getId() %></td>
        <td><%= col.getNombre() %></td>
        <td><%= col.getApellido() %></td>
        <td><%= col.getRol() %></td>
        <td><%= col.getTelefono() %></td>
        <td><%= col.getCorreo() %></td>
        <td><%= col.getEstado() %></td>
        <td><%= col.getHorario() %></td>
    </tr>

<%
    }
}
%>

</table>

<br><br>

<a href="registro.jsp">Registrar nuevo colaborador</a>
<a href="registro.jsp">
    Registrar nuevo colaborador
</a>

<br><br>

<a href="admin.html">
    Volver al panel
</a>

</body>
</html>