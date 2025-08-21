<%@page import="java.sql.SQLException"%>
<%@page import="modelo.Conexion"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>HOLA MUNDO</title>

    <!-- Bootstrap CSS local -->
    <link rel="stylesheet" href="css/bootstrap.min.css">
</head>
<body>

<div class="container mt-5">
  <div class="row justify-content-center">
    <div class="col-md-6">

      <div class="card shadow">
        <div class="card-body">

          <h4 class="card-title text-center mb-4">Inicio de Sesión</h4>

          <% 
            Conexion conectarDB = new Conexion();

            try {
              if (!conectarDB.obtener().isClosed()) {
          %>
                <div class="alert alert-success" role="alert">
                  ¡Conexión exitosa a la base de datos!
                </div>
          <%
              } 
            } catch (Exception e) { 
              throw new SQLException(e.getMessage());
            }
          %>

          <form action="usuarios_list.jsp" method="post">
            <div class="mb-3">
              <input type="text" class="form-control" id="cedula" placeholder="Número de Cédula" name="cedula">
            </div>
            <div class="mb-3">
              <input type="password" class="form-control" id="contra" placeholder="Contraseña" name="contra">
            </div>
            <div class="form-check mb-3">
              <input class="form-check-input" type="checkbox" name="remember" id="remember">
              <label class="form-check-label" for="remember">
                Recordarme
              </label>
            </div>
            <button type="submit" class="btn btn-primary w-100">Iniciar sesión</button>
          </form>

        </div>
      </div>

    </div>
  </div>
</div>

<!-- Bootstrap JS local -->
<script src="js/bootstrap.bundle.min.js"></script>

</body>
</html>
