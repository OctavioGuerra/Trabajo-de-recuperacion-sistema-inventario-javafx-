package com.example.sistemadeinventario.controller;

import com.example.sistemadeinventario.HelloApplication;
import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.model.Producto;
import com.example.sistemadeinventario.model.ProductoDigital;
import com.example.sistemadeinventario.model.ProductoFisico;
import com.example.sistemadeinventario.repository.ServiceSistemaInventario;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.util.Optional;

public class SistemaInventarioViewController {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<Categoria> comboFiltrarCategoria;

    @FXML private TableView<Producto> tablaProductos;
    @FXML private TableColumn<Producto, Integer> colId;
    @FXML private TableColumn<Producto, String> colNombre;
    @FXML private TableColumn<Producto, Double> colPrecio;
    @FXML private TableColumn<Producto, Integer> colStock;
    @FXML private TableColumn<Producto, String> colTipo;
    @FXML private TableColumn<Producto, String> colCategoria;

    @FXML private TextField txtIdProducto;
    @FXML private TextField txtNombreProducto;
    @FXML private ComboBox<Categoria> comboCategoria;
    @FXML private ComboBox<String> comboTipo;
    @FXML private TextField txtPrecioProducto;
    @FXML private TextField txtStockProducto;

    private final ServiceSistemaInventario servicio = new ServiceSistemaInventario();
    private final ObservableList<Producto> listaProductos = FXCollections.observableArrayList();
    private final ObservableList<Categoria> listaCategorias = FXCollections.observableArrayList();
    private Producto productoSeleccionado;

    @FXML
    public void initialize() {
        configurarTabla();
        comboTipo.setItems(FXCollections.observableArrayList("Fisico", "Digital"));
        comboTipo.getSelectionModel().selectFirst();

        cargarCategorias();
        cargarProductos();
        configurarSeleccionTabla();
        configurarFiltroEnTiempoReal();
    }

    private void configurarTabla() {
        colId.setCellValueFactory(new PropertyValueFactory<>("idProducto"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));
        colStock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        colTipo.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().obtenerTipo()));
        colCategoria.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCategoria().getNombreCategoria()));

        tablaProductos.setItems(listaProductos);
    }

    private void cargarCategorias() {
        try {
            listaCategorias.setAll(servicio.obtenerCategoria());
            comboCategoria.setItems(listaCategorias);

            ObservableList<Categoria> filtroLista = FXCollections.observableArrayList();
            filtroLista.add(new Categoria(0, "Todas las categorias", ""));
            filtroLista.addAll(listaCategorias);
            comboFiltrarCategoria.setItems(filtroLista);
            comboFiltrarCategoria.getSelectionModel().selectFirst();
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexion", "No se pudieron cargar las categorias.");
        }
    }

    private void cargarProductos() {
        try {
            listaProductos.setAll(servicio.obtenerProducto());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de conexion", "No se pudieron cargar los productos.");
        }
    }

    private void configurarSeleccionTabla() {
        tablaProductos.getSelectionModel().selectedItemProperty().addListener((obs, viejaSeleccion, nuevaSeleccion) -> {
            if (nuevaSeleccion != null) {
                productoSeleccionado = nuevaSeleccion;
                txtIdProducto.setText(String.valueOf(nuevaSeleccion.obtenerId()));
                txtNombreProducto.setText(nuevaSeleccion.getNombre());
                txtPrecioProducto.setText(String.valueOf(nuevaSeleccion.getPrecio()));
                txtStockProducto.setText(String.valueOf(nuevaSeleccion.getStock()));
                comboTipo.setValue(nuevaSeleccion.obtenerTipo());
                comboCategoria.setValue(nuevaSeleccion.getCategoria());
            }
        });
    }

    private void configurarFiltroEnTiempoReal() {
        txtBuscar.textProperty().addListener((obs, viejoValor, nuevoValor) -> filtrarProductos());
        comboFiltrarCategoria.valueProperty().addListener((obs, viejoValor, nuevoValor) -> filtrarProductos());
    }

    private void filtrarProductos() {
        String texto = txtBuscar.getText() == null ? "" : txtBuscar.getText();
        Categoria catFiltro = comboFiltrarCategoria.getValue();
        int idCat = (catFiltro != null) ? catFiltro.obtenerId() : 0;

        try {
            listaProductos.setAll(servicio.buscarProducto(texto, idCat));
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo filtrar los productos.");
        }
    }

    @FXML
    private void btnAgregarProductoOnAction() {
        try {
            Producto nuevo = construirProductoDesdeFormulario(0);
            servicio.registrarProducto(nuevo);
            cargarProductos();
            btnLimpiarTablaOnAction();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Producto registrado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato invalido", "El precio y el stock deben ser numeros validos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", "No se pudo registrar el producto.");
        }
    }

    @FXML
    private void btnActualizarOnAction() {
        if (productoSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccion requerida", "Selecciona un producto de la tabla para actualizar.");
            return;
        }

        try {
            Producto actualizado = construirProductoDesdeFormulario(productoSeleccionado.obtenerId());
            servicio.modificarProducto(actualizado);
            cargarProductos();
            btnLimpiarTablaOnAction();
            mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Producto actualizado correctamente.");
        } catch (NumberFormatException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Dato invalido", "El precio y el stock deben ser numeros validos.");
        } catch (IllegalArgumentException e) {
            mostrarAlerta(Alert.AlertType.WARNING, "Validacion", e.getMessage());
        } catch (SQLException e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de base de datos", "No se pudo actualizar el producto.");
        }
    }

    @FXML
    private void btnEliminarOnAction() {
        if (productoSeleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Seleccion requerida", "Selecciona un producto de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminacion");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("¿Deseas eliminar el producto '" + productoSeleccionado.getNombre() + "'?");

        Optional<ButtonType> res = confirmacion.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                servicio.eliminarProducto(productoSeleccionado.obtenerId());
                cargarProductos();
                btnLimpiarTablaOnAction();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Exito", "Producto eliminado.");
            } catch (SQLException e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo eliminar el producto.");
            }
        }
    }

    @FXML
    private void btnLimpiarTablaOnAction() {
        txtIdProducto.clear();
        txtNombreProducto.clear();
        txtPrecioProducto.clear();
        txtStockProducto.clear();
        comboCategoria.getSelectionModel().clearSelection();
        comboTipo.getSelectionModel().selectFirst();
        productoSeleccionado = null;
        tablaProductos.getSelectionModel().clearSelection();
    }

    @FXML
    private void btnAdministrarCategoria() {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("view/Sistema-categoria-view.fxml"));
            Scene scene = new Scene(loader.load());

            SistemaCategoriaViewController controller = loader.getController();
            controller.recibirCategoriaInicial(comboFiltrarCategoria.getValue());

            Stage stage = new Stage();
            stage.setTitle("Administracion de Categorias");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();

            cargarCategorias();
            cargarProductos();
        } catch (Exception e) {
            e.printStackTrace();
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la ventana de categorias.");
        }
    }

    private Producto construirProductoDesdeFormulario(int id) {
        String nombre = txtNombreProducto.getText();
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        String precioTxt = txtPrecioProducto.getText();
        String stockTxt = txtStockProducto.getText();
        if (precioTxt == null || precioTxt.trim().isEmpty() || stockTxt == null || stockTxt.trim().isEmpty()) {
            throw new NumberFormatException("Precio o stock vacio");
        }
        double precio = Double.parseDouble(precioTxt.trim());
        int stock = Integer.parseInt(stockTxt.trim());
        String tipo = comboTipo.getValue();
        Categoria categoria = comboCategoria.getValue();

        if ("Fisico".equalsIgnoreCase(tipo)) {
            return new ProductoFisico(categoria, id, nombre.trim(), precio, stock, 1.0, 1);
        } else {
            return new ProductoDigital(categoria, id, nombre.trim(), precio, stock, 1.0, "N/A");
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
