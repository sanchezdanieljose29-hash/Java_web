package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public interface SvlClientes {
	List obtenerPorid (int id);
	List obtenerTodos();
	void insert();
	void update();
	void delete();
}

public class SvlClientes {
	public class UsuarioDAOImpl implements clientesPOJO {
	    private Connection conexion;

	    public UsuarioDAOImpl(Connection conexion) {
	        this.conexion = conexion;
	    }

	    @Override
	    public Usuario obtenerPorId(int id) {
	        String sql = "SELECT * FROM usuarios WHERE id = ?";
	        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
	            stmt.setInt(1, id);
	            ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                return new Usuario(
	                    rs.getInt("id"),
	                    rs.getString("nombre"),
	                    rs.getString("email")
	                );
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    @Override
	    public List<Usuario> obtenerTodos() {
	        List<Usuario> lista = new ArrayList<>();
	        String sql = "SELECT * FROM usuarios";

	        try (Statement stmt = conexion.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            while (rs.next()) {
	                lista.add(new Usuario(
	                    rs.getInt("id"),
	                    rs.getString("nombre"),
	                    rs.getString("email")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return lista;
	    }

	    @Override
	    public void insertar(Usuario usuario) {
	        String sql = "INSERT INTO usuarios (nombre, email) VALUES (?, ?)";
	        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
	            stmt.setString(1, usuario.getNombre());
	            stmt.setString(2, usuario.getEmail());
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void actualizar(Usuario usuario) {
	        String sql = "UPDATE usuarios SET nombre = ?, email = ? WHERE id = ?";
	        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
	            stmt.setString(1, usuario.getNombre());
	            stmt.setString(2, usuario.getEmail());
	            stmt.setInt(3, usuario.getId());
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void eliminar(int id) {
	        String sql = "DELETE FROM usuarios WHERE id = ?";
	        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
	            stmt.setInt(1, id);
	            stmt.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
}
	
}
