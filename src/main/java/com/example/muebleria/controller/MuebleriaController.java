
package com.example.muebleria.controller;

import com.example.muebleria.app.AppNavigator;
import com.example.muebleria.dao.MuebleriaDAO;
import com.example.muebleria.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;

public class MuebleriaController {
    @FXML private TableView<Mueble> tablaMueble;
    @FXML private TableColumn<Mueble, Integer> colIdMueble;
    @FXML private TableColumn<Mueble, String> colTipo;
    @FXML private TableColumn<Mueble, String> colNombreMueble;
    @FXML private TableColumn<Mueble, Integer> colStock;
    @FXML private TableColumn<Proveedor, String> colMarca;
    @FXML private TableColumn<Mueble, Integer> colPrecio;

    @FXML private ComboBox cmbTipo;
    @FXML private TextField txtId;
    @FXML private ComboBox cmbProveedor;
    @FXML private TextField txtNombreMueble;
    @FXML private TextField txtPrecio;
    @FXML private TextField txtStock;
    @FXML private TextField txtMaterial;
    @FXML private ComboBox cmbForma;
    @FXML private TextField txtRepisas;
    @FXML private TextField txtPlazas;
    @FXML private CheckBox chkRuedas;
    @FXML private CheckBox chkReclinable;
    @FXML private CheckBox chkPuertas;
    @FXML private Label lblEstado;

    private final MuebleriaDAO muebleriaDao = new MuebleriaDAO();
    private final ObservableList<Mueble> listaMuebles = FXCollections.observableArrayList();

    @FXML
    public void initialize() throws SQLException {
        cmbTipo.getItems().addAll("Mesa","Bibilioteca","Sofa");
        cmbForma.getItems().addAll("Redonda","Cuadrada","Rectangular");
        colIdMueble.setCellValueFactory(new PropertyValueFactory<>("idMueble"));
        colTipo.setCellValueFactory(cellData -> {
            Mueble prod = cellData.getValue();
            String tipo="";
            if (prod instanceof Sofa) {
                tipo = "Sofa";
            } else if (prod instanceof Mesa) {
                tipo = "Mesa";
            }else if (prod instanceof Biblioteca) {
                tipo = "Biblioteca";
            }
            return new SimpleStringProperty(tipo);
        });
        colNombreMueble.setCellValueFactory(new PropertyValueFactory<>("nombreMueble"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("idProveedor"));
        tablaMueble.setItems(getMuebles());
        cargarProductos();
    }

    private ObservableList<Mueble> getMuebles() {
        return listaMuebles;
    }

    @FXML
    private void guardarProducto() throws SQLException {
            String id=txtId.getText();
            String nombre=txtNombreMueble.getText();
            String proveedorTxt = cmbProveedor.getValue().toString();
            String stockTxt = txtStock.getText();
            String material = txtMaterial.getText();
            String repisasTxt = txtRepisas.getText();
            boolean puertas = chkPuertas.isSelected();
            String forma = cmbForma.getValue().toString();
            boolean ruedas = chkRuedas.isSelected();
            String plazasTxt = txtPlazas.getText();
            boolean reclinable = chkReclinable.isSelected();

            int stock = Integer.parseInt(stockTxt);
            int plazas = Integer.parseInt(plazasTxt);
            int proveedor = Integer.parseInt(proveedorTxt);
            int repisas = Integer.parseInt(repisasTxt);

        if (cmbTipo.getValue().equals("Mesa")) {
            Mesa m= new Mesa(id,nombre,stock,proveedor,forma,ruedas,material);
            MuebleriaDAO.insertar(m);
        }
        else  if (cmbTipo.getValue().equals("Biblioteca")){
            Biblioteca b = new Biblioteca(id,nombre,stock,proveedor, repisas, puertas, material);
            MuebleriaDAO.insertar(b);
        } else {
            Sofa s = new Sofa(id, nombre, stock, proveedor, plazas, reclinable);
            MuebleriaDAO.insertar(s);
        }
            limpiarFormulario();
    }

    @FXML
    private void eliminar() throws SQLException {
        Mueble seleccionado = tablaMueble.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setTitle("Selecciona un Producto");
            alerta.setHeaderText(null);
            alerta.setContentText("Selecciona una fila de la tabla antes de eliminar.");
            alerta.showAndWait();
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar a " + seleccionado.getNombreMueble() + "?");
        confirmacion.setContentText("Esta acción quitará el registro de la lista actual.");
        confirmacion.showAndWait().filter(respuesta -> respuesta == javafx.scene.control.ButtonType.OK)
                .ifPresent(respuesta -> {
                    try {
                        MuebleriaDAO.eliminar(seleccionado.getIdMueble());
                    } catch (SQLException e) {
                        throw new RuntimeException(e);
                    }
                });
        cargarProductos();
    }



    private void cargarProductos() throws SQLException {
        try {
            listaMuebles.setAll(MuebleriaDAO.obtenerMuebles());
            lblEstado.setText("Productos cargados: " + getMuebles().size());
        } catch (SQLException e) {
            mostrarError("No fue posible cargar los productos. Revisa MySQL y la conexión.", e);
        }
    }

    @FXML
    private void limpiarFormulario() {
        txtNombreMueble.clear();
        txtStock.clear();
    }

    @FXML
    private void abrirProveedores() {
        AppNavigator.showView("Marca-view.fxml", "Registrar Proveedor");
    }

    private void mostrarError(String mensaje, Exception e) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(mensaje);
        alert.setContentText(e.getMessage());
        alert.showAndWait();
        lblEstado.setText("Se produjo un error. Revisa la conexión.");
        e.printStackTrace();
    }
}
