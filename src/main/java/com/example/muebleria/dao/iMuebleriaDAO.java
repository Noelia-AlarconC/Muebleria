package com.example.muebleria.dao;

import com.example.muebleria.model.Mueble;
import java.sql.SQLException;
import java.util.List;

public interface iMuebleriaDAO {

    static List<Mueble> obtenerMuebles() throws SQLException {
        return null;
    }

    static void insertar(Mueble mueble) throws SQLException {
    }

    static void actualizar(Mueble mueble) throws SQLException {
    }

    static void eliminar(int idMueble) throws SQLException {
    }
}
