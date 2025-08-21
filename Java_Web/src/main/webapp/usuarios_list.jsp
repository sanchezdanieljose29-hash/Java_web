<%@ page import="java.util.List"%>
<%@ page import="modelo.Cliente"%>

<html>
<head>
<title>Lista de Usuarios</title>
<!-- Bootstrap CSS local -->
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>
	<h2>Usuarios Registrados</h2>
	<table border="1" cellpadding="5" cellspacing="0">
		<tr>
			<th>ID</th>
			<th>Cédula</th>
			<th>Nombre y Apellido</th>
			<th>Contraseña</th>
			<th>Acciones</th>
		</tr>

		<%
		List<Cliente> usuarios = (List<Cliente>) request.getAttribute("usuarios");
		if (usuarios != null) {
			for (Cliente c : usuarios) {
		%>
		<tr>
			<td><%=c.getId()%></td>
			<td><%=c.getIdCard()%></td>
			<td><%=c.getNombresApe()%></td>
			<td><%=c.getContrasena()%></td>
			<td>
				<form action="usuariosActualizar.jsp" method="post"
					style="display: inline;">
					<input type="hidden" name="id" value="<%=c.getId()%>">
					<button type="submit" name="accion" value="EditarFormulario">Actualizar</button>
				</form> <!-- Botón para eliminar -->
				
				
				<form action="UsuariosServlet" method="post"
					style="display: inline;">
					<input type="hidden" name="id" value="<%=c.getId()%>">
					<button type="submit" name="accion" value="Eliminar">Eliminar</button>
				</form>
			</td>
		</tr>
		<%
		}
		}
		%>
	</table>
	<!-- Bootstrap JS local -->
<script src="js/bootstrap.bundle.min.js"></script>
</body>
</html>
