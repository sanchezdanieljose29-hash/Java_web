<%@ page import="modelo.Cliente"%>

<html>
<head>
<title>Actualizar Usuario</title>
</head>
<body>
	<h2>Actualizar Usuario</h2>

	<%
	Cliente usuario = (Cliente) request.getAttribute("Cliente"); // El Servlet manda este objeto
	%>

	<form action="UsuariosServlet" method="post">
		<label for="id_card">Cedula:</label><br>
  <input type="text" id="i_card" name="id_card" value=""><br>
  <label for="nombre_ape">Nombre y Apellido:</label><br>
  <input type="text" id="nombres_ape" name="nombres_ape" value=""><br>
  <label for="nombre_ape">Contraseña:</label><br>
  <input type="text" id="contrasena" name="contrasena" value=""><br><br>


		<!-- Botón de actualización -->
		<button type="submit" name="accion" value="Actualizar">Actualizar</button>
		<a href="UsuariosServlet?accion=Actualizar">Cancelar</a>

	</form>
</body>
</html>
