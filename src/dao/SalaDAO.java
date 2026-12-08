package dao;

import config.ConexionBD;
import modelo.Sala;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalaDAO {

    public List<Sala> listarActivas() {
        List<Sala> lista = new ArrayList<>();
        String sql = "SELECT * FROM sala WHERE activa = 1 OR activa IS NULL ORDER BY modalidad, nombre";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Sala(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("modalidad"),
                    rs.getTime("hora_apertura").toLocalTime(),
                    rs.getTime("hora_cierre").toLocalTime(),
                    rs.getBoolean("activa")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar salas: " + e.getMessage());
        }
        return lista;
    }
}