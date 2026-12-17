package com.example.muebleria.controller;

import com.example.muebleria.app.AppNavigator;
import com.example.muebleria.dao.ProveedorDAO;
import com.example.muebleria.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class ProveedorController {
    @FXML private TableView<Proveedor> tablaMarca;
    @FXML private TableColumn<Proveedor, Integer> colIdMarca;
    @FXML private TableColumn<Proveedor, String> colNombreMarca;
    @FXML private TableColumn<Proveedor, Integer> colTelefono;

    @FXML private TextField txtNombreMarca;
    @FXML private TextField txtTelefono;
    @FXML private Label lblMensaje;

    private final ProveedorDAO proveedorDAO = new ProveedorDAO();
    private final ObservableList<Proveedor> listaProveedores = FXCollections.observableArrayList();

    @FXML
    public void initialize() throws SQLException {
        colIdMarca.setCellValueFactory(new PropertyValueFactory<>("idProveedor"));
        colNombreMarca.setCellValueFactory(new PropertyValueFactory<>("nombreProveedor"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefonoContacto"));
        tablaMarca.setItems(getMarcas());
        cargarMarcas();
    }

    private ObservableList<Proveedor> getMarcas() {
        return listaProveedores;
    }

    @FXML
    private void guardarMarca() throws SQLException {
        String nombre=txtNombreMarca.getText();
        String telefonoTxt=txtTelefono.getText();
        int telefono=Integer.parseInt(telefonoTxt);
        Proveedor proveedor = new Proveedor(1,nombre,telefono);
        ProveedorDAO.insertar(proveedor);
        limpiarFormulario();
    }

    @FXML
    private void eliminarMarca() throws SQLException {
        Proveedor seleccionado = tablaMarca.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Proveedor");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getNombreProveedor() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == javafx.scene.control.ButtonType.OK)
                .ifPresent(respuesta -> {
                    try {
                        ProveedorDAO.eliminar(seleccionado.getIdProveedor());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                });
        cargarMarcas();
    }

    private void cargarMarcas() throws SQLException {
        try {
            listaProveedores.setAll(ProveedorDAO.obtenerProveedores());
            lblMensaje.setText("Productos cargados: " + getMarcas().size());
        } catch (SQLException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.", e);
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtNombreMarca.clear();
        txtTelefono.clear();
    }

    @FXML
    private void volverMuebleria() {
        AppNavigator.showView("main-view.fxml", "Muebleria - Espacio Deco");
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblMensaje.setText("Se produjo un error. Revisa la conexión.");
        e.printStackTrace();
    }
}
