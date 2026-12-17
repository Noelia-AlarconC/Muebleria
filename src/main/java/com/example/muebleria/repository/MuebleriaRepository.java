package com.example.muebleria.repository;

public class MuebleriaRepository {
}

/* REFERENCIA

package cl.duoc.gestorproductos.repository;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import cl.duoc.gestorproductos.dao.ProductoDao;
import cl.duoc.gestorproductos.model.Producto;
import java.sql.SQLException;

public class ProductoRepository {
    private final ProductoDao productoDao = new ProductoDao();
    private final ObservableList<Producto> productos = FXCollections.observableArrayList();

    public ObservableList<Producto> getProductos() {
        return productos;
    }

    public void insertar(Producto producto) throws SQLException {
        productoDao.insertar(producto);
        cargarProductos();
    }

    public void eliminar(int id) throws SQLException {
        productoDao.eliminar(id);
        cargarProductos();
    }

    public void cargarProductos() throws SQLException {
        productos.setAll(productoDao.listarTodos());
    }

}
*/