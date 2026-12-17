package com.example.muebleria.dao;

import com.example.muebleria.database.ConexionMuebleria;
import com.example.muebleria.model.Biblioteca;
import com.example.muebleria.model.Mesa;
import com.example.muebleria.model.Mueble;
import com.example.muebleria.model.Sofa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MuebleriaDAO implements iMuebleriaDAO {

    public static List<Mueble> obtenerMuebles() throws SQLException {
        List<Mueble> listaMuebles = new ArrayList<>();

        String sql = "SELECT * FROM Mueble";
        try (Connection con = ConexionMuebleria.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int tipo;
            while (rs.next()) {
                tipo = rs.getInt("FK_idTipo");
                if (tipo == 1) {
                    listaMuebles.add(new Mesa(
                            rs.getString("idMueble"),
                            rs.getString("nombreMueble"),
                            rs.getInt("stock"),
                            rs.getInt("FK_idProveedor"),
                            rs.getString("forma"),
                            rs.getBoolean("ruedas"),
                            rs.getString("material")

                    ));
                } else if (tipo == 2) {
                    listaMuebles.add(new Biblioteca(
                            rs.getString("idMueble"),
                            rs.getString("nombreMueble"),
                            rs.getInt("stock"),
                            rs.getInt("FK_idProveedor"),
                            rs.getInt("repisas"),
                            rs.getBoolean("puertas"),
                            rs.getString("material")
                    ));
                } else if (tipo == 3) {
                    listaMuebles.add(new Sofa(
                            rs.getString("idMueble"),
                            rs.getString("nombreMueble"),
                            rs.getInt("stock"),
                            rs.getInt("FK_idProveedor"),
                            rs.getInt("plazas"),
                            rs.getBoolean("reclinable")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaMuebles;
    }

    public static void insertar(Mueble mueble) throws SQLException {
        if (mueble instanceof Mesa) {
            Mesa mesa = (Mesa) mueble;
            String sql = "INSERT INTO mueble(nombreMueble, stock, FK_idProveedor, forma, ruedas, material, FK_idTipo, idMueble) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, mesa.getNombreMueble());
            ps.setInt(2, mesa.getStock());
            ps.setInt(3, mesa.getIdProveedor());
            ps.setString(4, mesa.getForma());
            ps.setBoolean(5, mesa.isRuedas());
            ps.setString(6,mesa.getMaterial());
            ps.setInt(7,1);
            ps.setString(8,mesa.getIdMueble());
            ps.executeUpdate();
        }
        else if (mueble instanceof Biblioteca) {
            Biblioteca bibl = (Biblioteca) mueble;
            String sql = "INSERT INTO mueble(nombreMueble, stock, FK_idProveedor, repisas, puertas, material, FK_idTipo, idMueble ) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bibl.getNombreMueble());
            ps.setInt(2, bibl.getStock());
            ps.setInt(3, bibl.getIdProveedor());
            ps.setInt(4,bibl.getCantidadRepisas());
            ps.setBoolean(5,bibl.isPuertas());
            ps.setString(6,bibl.getMaterial());
            ps.setInt(7,2);
            ps.setString(8,bibl.getIdMueble());
            ps.executeUpdate();
        }
        else if (mueble instanceof Sofa) {
            Sofa sofa = (Sofa) mueble;
            String sql = "INSERT INTO mueble(nombreMueble, stock, FK_idProveedor, plazas, reclinable, FK_idTipo, idMueble) VALUES (?, ?, ?, ?, ?, ?, ?)";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sofa.getNombreMueble());
            ps.setInt(2, sofa.getStock());
            ps.setInt(3, sofa.getIdProveedor());
            ps.setInt(4,sofa.getPlazas());
            ps.setBoolean(5, sofa.isReclinable());
            ps.setInt(6,3);
            ps.setString(7, sofa.getIdMueble());
            ps.executeUpdate();
        }
    }

    public static void actualizar(Mueble mueble) throws SQLException {
        if (mueble instanceof Mesa) {
            Mesa mesa = (Mesa) mueble;
            String sql = "UPDATE mueble SET nombreMueble=?, stock=?, FK_idProveedor=?, forma=?, ruedas=?, repisas=null, puertas=null, plazas=null, reclinable=null, material=?, FK_idTipo=1 WHERE idMueble = ?";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, mesa.getNombreMueble());
            ps.setInt(2, mesa.getStock());
            ps.setInt(3, mesa.getIdProveedor());
            ps.setString(4, mesa.getForma());
            ps.setBoolean(5, mesa.isRuedas());
            ps.setString(6,mesa.getMaterial());
            ps.setString(7, mesa.getIdMueble());
            ps.executeUpdate();
        }
        else if (mueble instanceof Biblioteca) {
            Biblioteca bibl = (Biblioteca) mueble;
            String sql = "UPDATE mueble SET nombreMueble=?, stock=?, FK_idProveedor=?, forma=null, ruedas=null, repisas=?, puertas=?, plazas=null, reclinable=null, material=?, FK_idTipo=2 WHERE idMueble = ?";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, bibl.getNombreMueble());
            ps.setInt(2, bibl.getStock());
            ps.setInt(3, bibl.getIdProveedor());
            ps.setInt(4,bibl.getCantidadRepisas());
            ps.setBoolean(5,bibl.isPuertas());
            ps.setString(6,bibl.getMaterial());
            ps.setString(7,bibl.getIdMueble());
            ps.executeUpdate();
        }
        else if (mueble instanceof Sofa) {
            Sofa sofa = (Sofa) mueble;
            String sql = "UPDATE mueble SET nombreMueble=?, stock=?, FK_idProveedor=?, forma=null, ruedas=null, repisas=null, puertas=null, plazas=?, reclinable=?, material=null, FK_idTipo=3 WHERE idMueble = ?";
            Connection con = ConexionMuebleria.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, sofa.getNombreMueble());
            ps.setInt(2, sofa.getStock());
            ps.setInt(3, sofa.getIdProveedor());
            ps.setInt(4,sofa.getPlazas());
            ps.setBoolean(5, sofa.isReclinable());
            ps.setString(6,sofa.getIdMueble());
            ps.executeUpdate();
        }
    }

    public static void eliminar(String idMueble) throws SQLException {
        String sql = "DELETE FROM mueble WHERE idMueble = ?";
        Connection con = ConexionMuebleria.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, idMueble);
        ps.executeUpdate();
    }
}
