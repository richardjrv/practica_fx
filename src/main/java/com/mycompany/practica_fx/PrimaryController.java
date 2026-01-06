package com.mycompany.practica_fx;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrimaryController {

    @FXML private TableView<Producto> table;
    @FXML private TableColumn<Producto, String> colCodigo, colNombre, colCategoria, colEstado;
    @FXML private TableColumn<Producto, Double> colPrecio;

    @FXML private TextField txtCodigo, txtNombre, txtPrecio;
    @FXML private ComboBox<String> cbmCategoria;
    @FXML private ComboBox<String> cbmEstado; 
    @FXML private Label lblEstadisticas;

    private ObservableList<Producto> lista = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        cbmCategoria.getItems().addAll("Alimentos", "Bebidas", "Limpieza", "Hogar");
        cbmEstado.getItems().addAll("Disponible", "Agotado", "En Oferta");

        table.setItems(lista);

        table.getSelectionModel().selectedItemProperty().addListener((obs, old, newVal) -> {
            if (newVal != null) {
                txtCodigo.setText(newVal.getCodigo());
                txtNombre.setText(newVal.getNombre());
                cbmCategoria.setValue(newVal.getCategoria());
                cbmEstado.setValue(newVal.getEstado());
                txtPrecio.setText(String.valueOf(newVal.getPrecio()));
            }
        });
    }

    // ESTOS NOMBRES DEBEN COINCIDIR CON EL FXML
    @FXML
    private void accionAgregar() { // Antes era accionGuardar
        try {
            Producto p = new Producto(txtCodigo.getText(), txtNombre.getText(), 
                cbmCategoria.getValue(), cbmEstado.getValue(), 
                Double.parseDouble(txtPrecio.getText()));
            lista.add(p);
            accionLimpiar();
            if(lblEstadisticas != null) lblEstadisticas.setText("Productos: " + lista.size());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @FXML
    private void accionModificar() { // Antes era accionEditar
        Producto sel = table.getSelectionModel().getSelectedItem();
        if (sel != null) {
            sel.setNombre(txtNombre.getText());
            sel.setCategoria(cbmCategoria.getValue());
            sel.setEstado(cbmEstado.getValue());
            sel.setPrecio(Double.parseDouble(txtPrecio.getText()));
            table.refresh();
        }
    }

    @FXML
    private void accionEliminar() {
        Producto sel = table.getSelectionModel().getSelectedItem();
        if (sel != null) {
            lista.remove(sel);
            accionLimpiar();
            if(lblEstadisticas != null) lblEstadisticas.setText("Productos: " + lista.size());
        }
    }

    @FXML
    private void accionLimpiar() {
        txtCodigo.clear(); txtNombre.clear(); txtPrecio.clear();
        cbmCategoria.setValue(null); cbmEstado.setValue(null);
        table.getSelectionModel().clearSelection();
    }
}