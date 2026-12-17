
package com.example.muebleria.controller;

import com.example.muebleria.app.AppNavigator;
import com.example.muebleria.dao.MuebleriaDAO;
import com.example.muebleria.dao.ProveedorDAO;
import com.example.muebleria.model.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.List;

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
    @FXML private ComboBox<Proveedor> cmbProveedor;
    @FXML private TextField txtNombreMueble;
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
    private final ProveedorDAO proveedorDao = new ProveedorDAO();
    private Mueble enEdicion;

    @FXML
    public void initialize() throws SQLException {
        cmbTipo.getItems().addAll("Mesa","Biblioteca","Sofa");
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
        cargarMarcas();
        limpiarFormulario();
    }

    private void cargarMarcas() throws SQLException {
        List<Proveedor> marca = proveedorDao.obtenerProveedores();
        ObservableList<Proveedor> lista = FXCollections.observableArrayList(marca);
        cmbProveedor.setItems(lista);
    }

    private ObservableList<Mueble> getMuebles() {
        return listaMuebles;
    }

    @FXML
    private void guardarProducto() throws SQLException {
            String id=txtId.getText();
            if (id == null) {throw new IllegalArgumentException("La id no puede estar vacia.");}
            String nombre=txtNombreMueble.getText();
            if (nombre == null) {throw new IllegalArgumentException("El nombre no puede estar vacio.");}
            Proveedor proveedorTxt = cmbProveedor.getValue();
            if (proveedorTxt == null) {throw new IllegalArgumentException("El proveedor no puede estar vacio.");}
            String material = txtMaterial.getText();
            if (material == null && !cmbTipo.getValue().equals("Sofa")) {throw new IllegalArgumentException("El material no puede estar vacio.");}
            boolean puertas = chkPuertas.isSelected();
            if (cmbForma.getValue() == null && "Mesa".equals(cmbTipo.getValue())) {throw new IllegalArgumentException("Selecciona una forma.");}
            String forma = (cmbForma.getValue() != null) ? cmbForma.getValue().toString() : "";
            boolean ruedas = chkRuedas.isSelected();
            boolean reclinable = chkReclinable.isSelected();

            int stock = leerEntero(txtStock.getText(), "stock: debe ser un número entero.");
            int plazas = 0;
            if ("Sofa".equals(cmbTipo.getValue())) {plazas = leerEntero(txtPlazas.getText(), "Plazas: debe ser un número entero.");
            if (plazas < 1 || plazas > 6) {throw new IllegalArgumentException("El sofá tiene que ser de 1 a 6 plazas.");}}
            int idMarca = proveedorTxt.getIdProveedor();
            int repisas = 0;
            if ("Biblioteca".equals(cmbTipo.getValue())) {repisas = leerEntero(txtRepisas.getText(), "repisas: debe ser un número entero.");
            if (repisas < 2 || repisas > 10) {throw new IllegalArgumentException("Las bibliotecas deben tener entre 2 a 10 repisas.");}}
        if (enEdicion == null) {
            if (cmbTipo.getValue().equals("Mesa")) {
                Mesa m = new Mesa(id, nombre, stock, idMarca, forma, ruedas, material);
                MuebleriaDAO.insertar(m);
            } else if (cmbTipo.getValue().equals("Biblioteca")) {
                Biblioteca b = new Biblioteca(id, nombre, stock, idMarca, repisas, puertas, material);
                MuebleriaDAO.insertar(b);
            } else if (cmbTipo.getValue().equals("Sofa")) {
                Sofa s = new Sofa(id, nombre, stock, idMarca, plazas, reclinable);
                MuebleriaDAO.insertar(s);
            }
        }else {
            if (cmbTipo.getValue().equals("Mesa")) {
                Mesa m = new Mesa(id, nombre, stock, idMarca, forma, ruedas, material);
                MuebleriaDAO.actualizar(m);
            } else if (cmbTipo.getValue().equals("Biblioteca")) {
                Biblioteca b = new Biblioteca(id, nombre, stock, idMarca, repisas, puertas, material);
                MuebleriaDAO.actualizar(b);
            } else if (cmbTipo.getValue().equals("Sofa")) {
                Sofa s = new Sofa(id, nombre, stock, idMarca, plazas, reclinable);
                MuebleriaDAO.actualizar(s);
            }
        }
            enEdicion = null;
            limpiarFormulario();
            cargarProductos();
    }

    private void seleccionarMarca(int idProveedor) {
        for (Proveedor proveedor : cmbProveedor.getItems()) {
            if (proveedor.getIdProveedor() == idProveedor) {
                cmbProveedor.getSelectionModel().select(proveedor);
                return;
            }
        }
        cmbProveedor.getSelectionModel().clearSelection();
        cmbProveedor.setValue(null);
    }
    
    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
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

    @FXML
    private void onEditar() {
        limpiarFormulario();
        Mueble seleccionada = tablaMueble.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            lblEstado.setText("Selecciona un tratamiento de la tabla para editar.");
            return;
        }
        enEdicion = seleccionada;
        lblEstado.setText("Editando:" + seleccionada.getNombreMueble());
            String tipo="";
            if (seleccionada instanceof Sofa) {
                tipo = "Sofa";
            } else if (seleccionada instanceof Mesa) {
                tipo = "Mesa";
            }else if (seleccionada instanceof Biblioteca) {
                tipo = "Biblioteca";
            }
        cmbTipo.setValue(tipo);
        txtId.setText(seleccionada.getIdMueble());
        seleccionarMarca(seleccionada.getIdProveedor());
        txtNombreMueble.setText(seleccionada.getNombreMueble());
        txtStock.setText(String.valueOf(seleccionada.getStock()));
        if (seleccionada instanceof Mesa mesa) {
            txtMaterial.setText(mesa.getMaterial());
            cmbForma.setValue(mesa.getForma());
            chkRuedas.setSelected(mesa.isRuedas());
        } else if (seleccionada instanceof Biblioteca biblioteca) {
            txtRepisas.setText(String.valueOf(biblioteca.getCantidadRepisas()));
            txtMaterial.setText(biblioteca.getMaterial());
            chkPuertas.setSelected(biblioteca.isPuertas());
        } else if (seleccionada instanceof Sofa sofa) {
            txtPlazas.setText(String.valueOf(sofa.getPlazas()));
            chkReclinable.setSelected(sofa.isReclinable());
        }
        txtNombreMueble.requestFocus();

    }

    @FXML
    private void onCancelar() {
        limpiarFormulario();
        lblEstado.setText("Edición cancelada.");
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
        cmbTipo.setValue(null);
        txtId.clear();
        txtNombreMueble.clear();
        txtStock.clear();
        cmbProveedor.setValue(null);
        txtMaterial.clear();
        cmbForma.setValue(null);
        chkRuedas.setSelected(false);
        txtPlazas.clear();
        chkReclinable.setSelected(false);
        txtRepisas.clear();
        chkPuertas.setSelected(false);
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
