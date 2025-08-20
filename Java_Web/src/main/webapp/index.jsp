<%@page import="java.sql.SQLException"%>
<%@page import="modelo.Conexion"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<!-- Bootstrap CSS desde CDN -->
    <link rel="stylesheet" href="css/bootstrap.min.css">
    
</head>
</head>
<body>

<%
	Conexion conectarDB = new Conexion();

try {
	if (!conectarDB.obtener().isClosed()) {
		out.println("<p>¡Conexión exitosa a la base de datos!</p>");
		// Aquí puedes realizar operaciones con la base de datos
	} 
}  catch (Exception e) { 
		throw new SQLException(e.getMessage());
		
	}
	%>



	<div class="form-register">
	   <h1 style="text-align: center">Ingresa los datos del cliente</h1>
		<form  name= "form"action="UsuariosServlet" method="post">
			<label for="id_card" class="botons">Número de Cédula:</label><br>
			<input type="number" name="id_card""Cédula"><br> <label
				for="nombres" class="botons">Ingresa nombre y apellido:</label><br>
			<input type="text" name="nombres_ape""Nombres"><br> <label
				for="contrasena" class="botons">Ingresa la contraseña:</label><br>
			<input type="password" name="contrasena""Contraseña"><br>
			<br> <input type="submit" name = "accion" class="botons" value="Registrar"><br>
			<br> <input type="submit" name = "accion" class="botons" value="Editar"><br>
			
		</form>
	</div>

	</form>
	
	<!-- Bootstrap JS local -->
<script src="js/bootstrap.bundle.min.js"></script>
  </body>


</body>
</html> 