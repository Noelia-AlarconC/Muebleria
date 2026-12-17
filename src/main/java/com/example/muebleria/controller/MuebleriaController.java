package com.example.muebleria.controller;

public class MuebleriaController {
}


/* REFERENCIA

package cl.duoc.gestorproductos.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import cl.duoc.gestorproductos.model.Producto;
import cl.duoc.gestorproductos.repository.ProductoRepository;

import java.math.BigDecimal;
import java.sql.SQLException;

public class ProductoController {
    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, BigDecimal> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;

    @FXML private TextField txtNombre;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;


    private final ProductoRepository repository = new ProductoRepository();

    @FXML
    public void initialize() throws SQLException {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        tablaProductos.setItems(repository.getProductos());
        cargarProductos();
    }

    @FXML
    private void guardarProducto() throws SQLException {
            String nombre=txtNombre.getText();
            String precioTxt=txtPrecio.getText();
            double precio= Double.parseDouble(precioTxt);
            String stockTxt=txtStock.getText();
            int stock=Integer.parseInt(stockTxt);
            Producto producto = new Producto(1,nombre,precio,stock);
            repository.insertar(producto);
            limpiarFormulario();
    }

    @FXML
    private void eliminarProducto() throws SQLException {
        repository.eliminar(8);
    }



    private void cargarProductos() throws SQLException {
            repository.cargarProductos();
    }

    @FXML
    private void limpiarFormulario() {
        txtNombre.clear();
        txtPrecio.clear();
        txtStock.clear();
     //   txtNombre.requestFocus();
    }
}
*/