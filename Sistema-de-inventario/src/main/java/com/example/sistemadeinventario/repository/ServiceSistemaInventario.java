package com.example.sistemadeinventario.repository;

import com.example.sistemadeinventario.dao.SistemaInventarioDAO;
import com.example.sistemadeinventario.dao.SistemaInventarioDaoMySql;
import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.model.Producto;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ServiceSistemaInventario {
    private final SistemaInventarioDAO dao;
    public ServiceSistemaInventario() {
        this.dao = new SistemaInventarioDaoMySql();
    }

    //esto es solo para categoria

    public ArrayList<Categoria> obtenerCategoria() throws SQLException{
        return new ArrayList<>(dao.listarCategoria());
    }

    public void registrarCategoria(Categoria categoria)  throws SQLException{
        if(categoria.getNombreCategoria() == null || categoria.getNombreCategoria().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre de la categoria no puede estar vacio ni ser nulo");
        }
        dao.agregarCategoria(categoria);
    }

    public void modificarCategoria(Categoria categoria) throws SQLException{
        if(categoria.getNombreCategoria() == null || categoria.getNombreCategoria().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre de la categoria no puede estar vacio ni ser nulo");
        }
        dao.actualizarCategoria(categoria);
    }

    public void eliminarCategoria(int idCategoria) throws SQLException{
        dao.eliminarCategoria(idCategoria);
    }

    //este es solo para podructos

    public ArrayList<Producto> obtenerProducto() throws SQLException {
        return new ArrayList<>(dao.listarProducto());
    }

    public void registrarProducto(Producto producto)  throws SQLException {
        validarProducto(producto);
        dao.agregarProducto(producto);
    }

    public void modificarProducto(Producto producto) throws SQLException{
        validarProducto(producto);
        dao.actualizarProducto(producto);
    }

    public void eliminarProducto(int idProducto) throws SQLException{
        dao.eliminarProducto(idProducto);
    }

    public ArrayList<Producto> buscarProducto(String nombre) throws SQLException{
        ArrayList<Producto> buscados = new ArrayList<>();
        List<Producto> productos = dao.listarProducto();
        for(Producto p : productos){
            if(p.getNombre().toLowerCase().contains(nombre.trim().toLowerCase())){
                buscados.add(p);
            }
        }
        return buscados;
    }

    public ArrayList<Producto> buscarProducto(String nombre, int idCategoria)throws SQLException{
        ArrayList<Producto> buscados = new ArrayList<>();
        List<Producto> productos = dao.listarProducto();
        for (Producto  p : productos){
            boolean coincideNombre= p.getNombre().toLowerCase().contains(nombre.trim().toLowerCase());
            boolean coincideCategoria= (idCategoria <= 0) || (p.getCategoria().obtenerId() == idCategoria);
            if(coincideCategoria && coincideNombre){
                buscados.add(p);
            }
        }
        return buscados;
    }

    // Validacion de reglas
    private void validarProducto(Producto producto){
        if(producto.getNombre() == null || producto.getNombre().trim().isEmpty()){
            throw new IllegalArgumentException("El nombre del producto es obligatorio");
        }
        if(producto.getPrecio() <= 0){
            throw new IllegalArgumentException("El precio no puede ser menor a cero");
        }
        if(producto.getStock() < 0){
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        if(producto.getCategoria() == null){
            throw new IllegalArgumentException("El producto tiene que teenr una categoria valida");
        }


        /* === INICIO EXTRAS FISICO/DIGITAL
        if (producto instanceof com.example.sistemadeinventario.model.ProductoFisico pf) {
            if (pf.getPeso() <= 0) {
                throw new IllegalArgumentException("El peso del producto fisico debe ser mayor a cero");
            }
            if (pf.getUbicacionPasillo() < 0) {
                throw new IllegalArgumentException("La ubicacion del pasillo no puede ser negativa");
            }
        } else if (producto instanceof com.example.sistemadeinventario.model.ProductoDigital pd) {
            if (pd.getTamanoMB() <= 0) {
                throw new IllegalArgumentException("El tamaño en MB debe ser mayor a cero");
            }
            if (pd.getFormatoArchivo() == null || pd.getFormatoArchivo().trim().isEmpty()) {
                throw new IllegalArgumentException("El formato del archivo digital es obligatorio");
            }
        }
        FIN EXTRAS FISICO/DIGITAL === */


    }
}
