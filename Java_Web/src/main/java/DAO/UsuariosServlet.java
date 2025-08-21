package DAO;

import jakarta.servlet.RequestDispatcher;
//Hereda (extends) de HttpServlet → esto significa que adquiere todo el comportamiento básico de un servlet (manejar peticiones HTTP).
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modelo.Cliente;
import modelo.Conexion;

import java.io.IOException;
import java.io.PrintWriter;
import java.security.PrivateKey;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.apache.tomcat.dbcp.dbcp2.PStmtKey;

/*UsuariosServlet es un objeto controlador (se encarga de orquestar la lógica de la petición).

Conexion es un objeto de servicio (da el acceso a la BD).

El modelo de datos (Usuario) sería un objeto entidad que representa la información que viaja. */

/**
 * Servlet implementation class UsuariosServlet
 */
@WebServlet(name = "UsuariosServlet", urlPatterns = "/UsuariosServlet")
public class UsuariosServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UsuariosServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String accion = request.getParameter("accion");

		switch (accion) {
		case "Registrar":
			registrarUsuario(request, response);
			break;

		case "Editar":
			VerRegistros(request, response); // aquí listamos los usuarios
			break;

		case "Eliminar":
			eliminarUsuario(request, response);
			break;

		case "Actualizar":
			ActualizarUsuario(request, response);
			break;

		case "Iniciar sesión":
			login(request, response);
			break;

		default:
			response.getWriter().println("Acción no válida");
			break;
		}

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

	protected void login(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String cedula = request.getParameter("cedula");
	    String contra = request.getParameter("contra");

	    boolean loginExitoso = false;

	    try {
	        Conexion conn = new Conexion();
	        Connection con = conn.obtener();

	        String sql = "SELECT * FROM usuarios WHERE email = ? AND password = ?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, cedula);
	        ps.setString(2, contra); // En producción: usar hash, no texto plano

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            loginExitoso = true;
	        }

	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        // Muestra el error al navegador (solo para pruebas)
	        response.setContentType("text/html;charset=UTF-8");
	        response.getWriter().println("<div>Error al conectar a la base de datos: " + e.getMessage() + "</div>");
	        return; // Importante: detener la ejecución si hay error
	    }

	    if (loginExitoso) {
	        response.sendRedirect("usuarios_list.jsp");
	    } else {
	        // Si login falla, redirigir a login.jsp con error
	        response.sendRedirect("login.jsp?error=1");
	    }
	}


	private void registrarUsuario(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// Set the type of the response
		// response.setContentType("text/html");

		// Get a PrintWriter object to write the response
		PrintWriter out = response.getWriter();

		String id_card = request.getParameter("id_card");
		String nombres_ape = request.getParameter("nombres_ape");
		String contrasena = request.getParameter("contrasena");

		String sql = "INSERT INTO `bd_veterinaria`.`tblusuario` (`id_card`, `nombres_ape`, `contrasena`) VALUES (?,?,?);";

		Conexion conn = new Conexion();

		try {

			PreparedStatement pStmt = conn.obtener().prepareStatement(sql);

			pStmt.setString(1, id_card);
			pStmt.setString(2, nombres_ape);
			pStmt.setString(3, contrasena);

			int rowsAffected = pStmt.executeUpdate();

			if (rowsAffected > 0) {
				// Response.getWriter().println(""Usuario Insertado!);
				response.sendRedirect("/Java_Web/index.jsp");

			} else {
				response.getWriter().println("Problema al insertar usuario!");

			}

		} catch (Exception e) {
			out.print(e.getMessage());
		}
	}

	private void VerRegistros(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("accion");

		if ("Editar".equals(action)) {
			List<Cliente> listaUsuarios = new ArrayList<>();

			try (Connection conn = Conexion.obtener();
					Statement stmt = conn.createStatement();
					ResultSet rs = stmt.executeQuery("SELECT id, id_card, nombres_ape, contrasena FROM tblusuario")) {

				while (rs.next()) {
					Cliente c = new Cliente();
					c.setId(rs.getInt("id"));
					c.setIdCard(rs.getInt("id_card"));
					c.setNombresApe(rs.getString("nombres_ape"));
					c.setContrasena(rs.getString("contrasena"));
					listaUsuarios.add(c);
				}

			} catch (Exception e) {
				e.printStackTrace();
			}

			request.setAttribute("usuarios", listaUsuarios);
			RequestDispatcher rd = request.getRequestDispatcher("usuarios_list.jsp");
			rd.forward(request, response);
		}
	}

	private void eliminarUsuario(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String id = request.getParameter("id");
		String sql = "DELETE FROM tblusuario WHERE id = ?";

		try (Connection con = Conexion.obtener(); PreparedStatement pStmt = con.prepareStatement(sql)) {

			pStmt.setString(1, id);

			int rowsAffected = pStmt.executeUpdate();

			if (rowsAffected > 0) {
				// Redirigir nuevamente a la lista de usuarios
				response.sendRedirect("usuarios_list.jsp");
			} else {
				response.getWriter().println("⚠ No se pudo eliminar el usuario (ID no encontrado).");
			}

		} catch (Exception e) {
			throw new ServletException("Error eliminando usuario", e);
		}
	}

	private void ActualizarUsuario(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Obtener parámetros del formulario JSP
		String id = request.getParameter("id");
		String idCard = request.getParameter("idCard");
		String nombresApe = request.getParameter("nombres_ape");
		String contrasena = request.getParameter("contrasena");

		// 2. SQL de actualización
		String sql = "UPDATE tblusuario SET id_card = ?, nombres_ape = ?, contrasena = ? WHERE id = ?";

		try (Connection con = Conexion.obtener(); PreparedStatement pStmt = con.prepareStatement(sql)) {

			// 3. Setear valores
			pStmt.setString(1, idCard);
			pStmt.setString(2, nombresApe);
			pStmt.setString(3, contrasena);
			pStmt.setString(4, id);

			// 4. Ejecutar update
			int rowsAffected = pStmt.executeUpdate();

			if (rowsAffected > 0) {
				// 🔄 Después de actualizar, redirige a la acción Editar (listar usuarios)
				response.sendRedirect("UsuariosServlet?accion=Editar");
			} else {
				response.getWriter().println("⚠ No se pudo actualizar el usuario.");
			}

		} catch (Exception e) {
			throw new ServletException("Error al actualizar usuario", e);
		}
	}

}
