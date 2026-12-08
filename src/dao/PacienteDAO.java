package dao;

import config.ConexionBD;
import modelo.Paciente;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

	public List<Paciente> listarActivos() {
		List<Paciente> lista = new ArrayList<>();
		String sql = "SELECT * FROM paciente WHERE activo = 1 ORDER BY apellidos, nombre";

		try (Connection con = ConexionBD.getConexion();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {
				lista.add(mapearPaciente(rs));
			}
		} catch (SQLException e) {
			System.err.println("Error al listar pacientes: " + e.getMessage());
		}
		return lista;
	}

	public List<Paciente> buscar(String filtro) {
		List<Paciente> lista = new ArrayList<>();
		String sql = "SELECT * FROM paciente WHERE activo = 1 AND ("
				+ "num_identificacion LIKE ? OR nombre LIKE ? OR apellidos LIKE ?) "
				+ "ORDER BY apellidos, nombre";

		String patron = "%" + filtro + "%";

		try (Connection con = ConexionBD.getConexion();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, patron);
			ps.setString(2, patron);
			ps.setString(3, patron);

			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					lista.add(mapearPaciente(rs));
				}
			}
		} catch (SQLException e) {
			System.err.println("Error al buscar pacientes: " + e.getMessage());
		}
		return lista;
	}

	public void insertar(Paciente p) throws SQLException {
		String sql = "INSERT INTO paciente (tipo_identificacion, num_identificacion, nombre, apellidos, "
				+ "email, telefono, fecha_nacimiento, seguro, observaciones, activo) "
				+ "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 1)";

		try (Connection con = ConexionBD.getConexion();
				PreparedStatement ps = con.prepareStatement(sql)) {

			ps.setString(1, p.getTipoIdentificacion());

			if (p.getNumIdentificacion() == null || p.getNumIdentificacion().isBlank()) {
				ps.setNull(2, Types.VARCHAR);
			} else {
				ps.setString(2, p.getNumIdentificacion());
			}

			ps.setString(3, p.getNombre());
			ps.setString(4, p.getApellidos());
			ps.setString(5, p.getEmail());
			ps.setString(6, p.getTelefono());

			if (p.getFechaNacimiento() == null) {
				ps.setNull(7, Types.DATE);
			} else {
				ps.setDate(7, Date.valueOf(p.getFechaNacimiento()));
			}

			ps.setString(8, p.getSeguro());
			ps.setString(9, p.getObservaciones());

			ps.executeUpdate();
		}
	}

	private Paciente mapearPaciente(ResultSet rs) throws SQLException {
		Date sqlDate = rs.getDate("fecha_nacimiento");
		LocalDate fechaNac = (sqlDate != null) ? sqlDate.toLocalDate() : null;

		return new Paciente(
				rs.getInt("id"),
				rs.getString("tipo_identificacion"),
				rs.getString("num_identificacion"),
				rs.getString("nombre"),
				rs.getString("apellidos"),
				rs.getString("email"),
				rs.getString("telefono"),
				fechaNac,
				rs.getString("seguro"),
				rs.getString("observaciones"),
				rs.getBoolean("activo")
				);
	}
}