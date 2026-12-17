package com.example.muebleria.dao;

import com.example.muebleria.database.ConexionMuebleria;
import com.example.muebleria.model.Proveedor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAO {
    public List<Proveedor> obtenerProveedores() throws SQLException {
        List<Proveedor> listaProveedores = new ArrayList<>();

        String sql = "SELECT * FROM Proveedor";
        try (Connection con = ConexionMuebleria.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
            listaProveedores.add(new Proveedor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getInt("telefono")
            ));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return listaProveedores;
    }

    public void insertar(Proveedor proveedor) throws SQLException {
        String sql = "INSERT INTO Proveedor (nombre, telefono) VALUES (?, ?)";
        Connection con = ConexionMuebleria.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, proveedor.getNombreProveedor());
        ps.setInt(2,proveedor.getTelefonoContacto());
        ps.executeUpdate();
    }

    public void actualizar(Proveedor proveedor) throws SQLException {
        String sql = "UPDATE Proveedor SET nombre = ?, telefono = ? WHERE id = ?";
        Connection con = ConexionMuebleria.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, proveedor.getNombreProveedor());
        ps.setInt(2,proveedor.getTelefonoContacto());
        ps.setInt(3,proveedor.getIdProveedor());
        ps.executeUpdate();
    }

    public void eliminar(int id) throws SQLException {
    String sql = "DELETE FROM Proveedor WHERE id = ?";
    Connection con = ConexionMuebleria.getConnection();
    PreparedStatement ps = con.prepareStatement(sql);
    ps.setInt(1, id);
    ps.executeUpdate();}
}
