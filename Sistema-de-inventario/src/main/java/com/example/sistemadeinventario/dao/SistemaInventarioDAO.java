package com.example.sistemadeinventario.dao;

import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.model.Producto;

import java.sql.SQLException;
import java.util.List;

public interface SistemaInventarioDAO {
    //metodos para Categoria
    List<Categoria> listarCategoria() throws SQLException;
    void agregarCategoria(Categoria categoria) throws SQLException;
    void actualizarCategoria(Categoria categoria)throws SQLException;
    void eliminarCategoria(int idCategoria)throws SQLException;

    //metodos para producto
    List<Producto> listarProducto()throws SQLException;
    void agregarProducto(Producto producto)throws SQLException;
    void actualizarProducto(Producto producto)throws SQLException;
    void eliminarProducto(int idProducto)throws SQLException;
}
