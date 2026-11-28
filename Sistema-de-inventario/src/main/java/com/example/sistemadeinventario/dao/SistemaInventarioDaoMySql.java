package com.example.sistemadeinventario.dao;

import com.example.sistemadeinventario.conexion.ConexionMySql;
import com.example.sistemadeinventario.model.Categoria;
import com.example.sistemadeinventario.model.Producto;
import com.example.sistemadeinventario.model.ProductoDigital;
import com.example.sistemadeinventario.model.ProductoFisico;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SistemaInventarioDaoMySql implements SistemaInventarioDAO{
    @Override
    public List<Categoria> listarCategoria() throws SQLException {
        List<Categoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM categoria";
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            List<Categoria> categorias = new ArrayList<>();
            while(rs.next()){
                Producto producto;
                String tipo = rs.getString("tipo");
                Categoria cat = new Categoria(
                        rs.getInt("id_categoria"),
                        rs.getString("nombre_categoria")
                );
                if(tipo.equalsIgnoreCase("Producto_fisico")){
                    producto = new ProductoFisico(
                            cat,
                            rs.getInt("id_producto"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            1.0,
                            1
                    );
                }else{
                    producto = new ProductoDigital(
                            cat,
                            rs.getInt("id_producto"),
                            rs.getString("nombre"),
                            rs.getDouble("precio"),
                            rs.getInt("stock"),
                            1.0,
                            1.0,
                            ".EXE"
                    );
                }
                lista.add(producto);
            }
        }
    }

    @Override
    public void agregarCategoria(Categoria categoria) throws SQLException {

    }

    @Override
    public void eliminarCategoria(int idCategoria) throws SQLException {

    }

    @Override
    public void actualizarCategoria(Categoria categoria) throws SQLException {

    }

    @Override
    public List<Producto> listarProducto() throws SQLException {
        return List.of();
    }

    @Override
    public void eliminarProducto(int idProducto) throws SQLException {

    }

    @Override
    public void agregarProducto(Producto producto) throws SQLException {

    }

    @Override
    public void actualizarProducto(Producto producto) throws SQLException {

    }
}
