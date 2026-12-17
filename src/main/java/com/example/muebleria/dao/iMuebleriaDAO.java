package com.example.muebleria.dao;

import com.example.muebleria.model.Mueble;
import java.sql.SQLException;
import java.util.List;

public interface iMuebleriaDAO {

    List<Mueble> obtenerMuebles() throws SQLException;

    void insertar(Mueble mueble) throws SQLException;

    void actualizar(Mueble mueble) throws SQLException;

    void eliminar(String idMueble) throws SQLException;
}
