package dao;

import config.ConexionBD;
import modelo.TipoPrueba;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoPruebaDAO {

    public List<TipoPrueba> listarActivas() {
        List<TipoPrueba> lista = new ArrayList<>();
        String sql = "SELECT * FROM tipo_prueba WHERE activa = 1 OR activa IS NULL ORDER BY modalidad, nombre";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String prep = expandirPreparacion(rs.getString("preparacion"));
                lista.add(new TipoPrueba(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("modalidad"),
                    rs.getInt("duracion_minutos"),
                    prep,
                    rs.getBoolean("activa")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error al listar tipos de prueba: " + e.getMessage());
        }
        return lista;
    }

    private String expandirPreparacion(String raw) {
        if (raw == null) return "";
        switch (raw.trim()) {
            case "RX":
            	return "Retirar ropa y objetos metálicos de la zona de estudio. ";
            case "RMN":
                return "Retirar todo metal, relojes, tarjetas y maquillaje. Consentimiento RMN firmado. ";
            case "TAC":
                return "Retirar objetos metálicos de la zona.";
            case "MAMO":
                return "No aplicar desodorante, cremas ni talco el día de la prueba en la zona.";
            default:
                return raw;
        }
    }
    public List<TipoPrueba> buscar(String filtro) {
        List<TipoPrueba> lista = new ArrayList<>();
        String sql = "SELECT * FROM tipo_prueba "
                   + "WHERE (activa = 1 OR activa IS NULL) "
                   + "AND (nombre LIKE ? OR modalidad LIKE ?) "
                   + "ORDER BY modalidad, nombre";

        String patron = "%" + filtro + "%";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, patron);
            ps.setString(2, patron);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    String prep = expandirPreparacion(rs.getString("preparacion"));
                    lista.add(new TipoPrueba(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("modalidad"),
                        rs.getInt("duracion_minutos"),
                        prep,
                        rs.getBoolean("activa")
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar tipos de prueba: " + e.getMessage());
        }
        return lista;
    }
}