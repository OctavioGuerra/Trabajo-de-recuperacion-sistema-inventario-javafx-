package com.example.sistemadeinventario.controller;
import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.repository.ServiceSistemaInventario;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.SQLException;
import java.util.Optional;

public class SistemaCategoriaViewController {
    @FXML
    private TextField txtNombre;
    @FXML
    private TextField txtDescripcion;
    @FXML
    private TableView<Categoria> tablaCategoria;
    @FXML
    private TableColumn<Categoria, Integer> colId;
    @FXML
    private TableColumn<Categoria, String> colNombre;
    @FXML
    private TableColumn<Categoria, String> colDescripcion;

    private final ServiceSistemaInventario servicio = new ServiceSistemaInventario();
    private final ObservableList<Categoria> listaCategoria = FXCollections.observableArrayList();
    private Categoria categoriaSeleccionada;

    @FXML
    public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("idCategoria"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombreCategoria"));
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));

        tablaCategoria.setItems(listaCategoria);
        cargarCategorias();

        tablaCategoria.getSelectionModel().selectedItemProperty().addListener((obs, viejaSel, nuevaSel) -> {
            if (nuevaSel != null) {
                categoriaSeleccionada = nuevaSel;
                txtNombre.setText(nuevaSel.getNombreCategoria());
                txtDescripcion.setText(nuevaSel.getDescripcion());
            }
        });
    }

    public void recibirCategoriaInicial(Categoria categoria){
        if(categoria != null && categoria.obtenerId() >0){
            tablaCategoria.getSelectionModel().select(categoria);
        }
    }

    private void cargarCategorias(){
        try{
            listaCategoria.setAll(servicio.obtenerCategoria());
        }catch (SQLException E){
            mostrarAlerta(Alert.AlertType.ERROR, "Error de la conexion", "No se pudieron cargar las categorias");
        }
    }

    @FXML
    private void btnAgregarOnAction() {
        try {
            Categoria nueva = new Categoria(0, txtNombre.getText(), txtDescripcion.getText());
            servicio.registrarCategoria(nueva);
            cargarCategorias();
            limpiarFormulario();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Categoria agregada correctamente");
        }catch (IllegalArgumentException E){
            mostrarAlerta(Alert.AlertType.INFORMATION, "Validacion", E.getMessage());
        }catch (SQLException E){
            mostrarAlerta(Alert.AlertType.ERROR, "Error de la base de datos", "No se pudo guardar la categoria");
        }
    }

    @FXML
    private void btnModificarOnAction(){
        if(categoriaSeleccionada == null){
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccion requerida", "Seleccione una categoria de la tabla para modificar");
            return;
        }
        try {
            categoriaSeleccionada.setNombreCategoria(txtNombre.getText());
            categoriaSeleccionada.setDescripcion(txtDescripcion.getText());
            servicio.modificarCategoria(categoriaSeleccionada);
            cargarCategorias();
            limpiarFormulario();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Categoria modificada");
        }catch (IllegalArgumentException E){
            mostrarAlerta(Alert.AlertType.WARNING, "Validacion", E.getMessage());
        }catch (SQLException E){
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", "No se pudo modificar la categorias");
        }
    }

    @FXML
    private void btnEliminarOnAction(){
        if(categoriaSeleccionada == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccion requerida", "Seleccione una categoria a borrar");
            return;
        }
            Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
            confirmacion.setTitle("Confirmar eliminacion");
            confirmacion.setHeaderText(null);
            confirmacion.setContentText("¿Desea eliminar la categoria? "+ categoriaSeleccionada.getNombreCategoria());

            Optional<ButtonType> resultado = confirmacion.showAndWait();
            if(resultado.isPresent() && resultado.get() == ButtonType.OK){
                try {
                    servicio.eliminarCategoria(categoriaSeleccionada.obtenerId());
                    cargarCategorias();
                    limpiarFormulario();
                    mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Categoria eliminada");
                }catch (SQLException E){
                    mostrarAlerta(Alert.AlertType.ERROR, "No se pudo eliminar", E.getMessage());
                }
            }
        }

    @FXML
    private void limpiarFormulario() {
        txtNombre.clear();
        txtDescripcion.clear();
        categoriaSeleccionada = null;
        tablaCategoria.getSelectionModel().clearSelection();
    }


    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
