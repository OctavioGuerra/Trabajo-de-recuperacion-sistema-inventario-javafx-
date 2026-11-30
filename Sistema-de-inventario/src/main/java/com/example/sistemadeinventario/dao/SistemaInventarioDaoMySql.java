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
        String sql = "SELECT id_categoria, nombre, descripcion FROM categoria";
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()){
            while(resultSet.next()){
                Categoria categoria = new Categoria(
                        resultSet.getInt("id_categoria"),
                        resultSet.getString("nombre"),
                        resultSet.getString("descripcion")
                );
                lista.add(categoria);
            }
        }
        return lista;
    }

    @Override
    public void agregarCategoria(Categoria categoria) throws SQLException {
        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setString(1, categoria.getNombreCategoria());
            ps.setString(2, categoria.getDescripcion());
            ps.executeUpdate();
        }
    }
    @Override
    public void actualizarCategoria(Categoria categoria) throws SQLException {
        String sql = "UPDATE categoria SET nombre = ?, descripcion = ? WHERE id_categoria = ?";

        try(Connection connection = ConexionMySql.getConexion();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, categoria.getNombreCategoria());
            preparedStatement.setString(2, categoria.getDescripcion());
            preparedStatement.setInt(3, categoria.getIdCategoria());
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void eliminarCategoria(int idCategoria) throws SQLException {
        String sqlCheck = "SELECT COUNT(*) FROM producto WHERE id_categoria = ?";
        try(Connection connection = ConexionMySql.getConexion();
        PreparedStatement preparedStatementCheck = connection.prepareStatement(sqlCheck)){
            preparedStatementCheck.setInt(1, idCategoria);
            try(ResultSet resultSet = preparedStatementCheck.executeQuery()){
                if(resultSet.next() && resultSet.getInt(1) > 0){
                    throw new SQLException("No se puede eliminar la categoria porque tiene productos asociados.");
                }
            }
        }
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, idCategoria);
            preparedStatement.executeUpdate();
        }
    }


    @Override
    public List<Producto> listarProducto() throws SQLException {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT p.id_producto, p.nombre, p.precio, p.stock, p.tipo, " +//esta es para seleccionar el producto
                    /* === INICIO EXTRAS FISICO/DIGITAL
                    "p.peso, p.ubicacion_pasillo, p.tamano_mb, p.formato_archivo, " +
                    FIN EXTRAS FISICO/DIGITAL === */
                    "c.id_categoria, c.nombre AS nombre_categoria, c.descripcion " +//esta es para seleccionar la caracteristica
                    "FROM producto p INNER JOIN categoria c ON p.id_categoria = c.id_categoria";//DESDE producto (p) SE UNIRA A categoria (c)
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery()){
            while(resultSet.next()){
                Categoria categoria = new Categoria(
                        resultSet.getInt("id_categoria"),
                        resultSet.getString("nombre_categoria"),
                        resultSet.getString("descripcion")
                );

                Producto producto;
                String tipo = resultSet.getString("tipo");
                if (tipo != null && tipo.equalsIgnoreCase("Fisico")) {

                    /* === INICIO EXTRAS FISICO/DIGITAL ===
                    double peso = resultSet.getObject("peso") != null ? resultSet.getDouble("peso") : 1.0;
                    int pasillo = resultSet.getObject("ubicacion_pasillo") != null ? resultSet.getInt("ubicacion_pasillo") : 1;
                    producto = new ProductoFisico(categoria, resultSet.getInt("id_producto"),
                            resultSet.getString("nombre"), resultSet.getDouble("precio"),
                            resultSet.getInt("stock"), peso, pasillo);
                            === FIN EXTRAS FISICO/DIGITAL === */

                    producto = new ProductoFisico(
                            categoria,
                            resultSet.getInt("id_producto"),
                            resultSet.getString("nombre"),
                            resultSet.getDouble("precio"),
                            resultSet.getInt("stock"),
                            1.0,
                            1
                    );
                }else{

                    /* === INICIO EXTRAS FISICO/DIGITAL ===
                    double tamanoMB = resultSet.getObject("tamano_mb") != null ? resultSet.getDouble("tamano_mb") : 1.0;
                    String formato = resultSet.getString("formato_archivo") != null ? resultSet.getString("formato_archivo") : ".EXE";
                    producto = new ProductoDigital(categoria, resultSet.getInt("id_producto"),
                        resultSet.getString("nombre"), resultSet.getDouble("precio"),
                        resultSet.getInt("stock"), tamanoMB, formato);
                    === FIN EXTRAS FISICO/DIGITAL === */

                    producto = new ProductoDigital(
                            categoria,
                            resultSet.getInt("id_producto"),
                            resultSet.getString("nombre"),
                            resultSet.getDouble("precio"),
                            resultSet.getInt("stock"),
                            1.0,
                            ".EXE"
                    );
                }
                lista.add(producto);
            }
        }
        return lista;
    }

    @Override
    public void agregarProducto(Producto producto) throws SQLException {
        String sql = "INSERT INTO producto (nombre, precio, stock, tipo, id_categoria) VALUES (?,?,?,?,?)";

        /* === INICIO EXTRAS FISICO/DIGITAL === (Cambia esto por lo de arriba)
        String sql = "INSERT INTO producto (nombre, precio, stock, tipo, id_categoria, peso, ubicacion_pasillo, tamano_mb, formato_archivo) VALUES (?,?,?,?,?,?,?,?,?)";
        === FIN EXTRAS FISICO/DIGITAL === */

        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){

            preparedStatement.setString(1, producto.getNombre());
            preparedStatement.setDouble(2, producto.getPrecio());
            preparedStatement.setInt(3, producto.getStock());
            preparedStatement.setString(4, producto.obtenerTipo());
            preparedStatement.setInt(5, producto.getCategoria().obtenerId());
            /* === INICIO EXTRAS FISICO/DIGITAL ===
            asignarParametrosExtra(preparedStatement, producto, 6);
            === FIN EXTRAS FISICO/DIGITAL === */
            preparedStatement.executeUpdate();
        }
    }

    @Override
    public void actualizarProducto(Producto producto) throws SQLException {
        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, tipo = ?, id_categoria = ? WHERE id_producto = ?";

        /* === INICIO EXTRAS FISICO/DIGITAL === (cambiar por el de arriba)
        String sql = "UPDATE producto SET nombre = ?, precio = ?, stock = ?, tipo = ?, id_categoria = ?, peso = ?, ubicacion_pasillo = ?, tamano_mb = ?, formato_archivo = ? WHERE id_producto = ?";
        === FIN EXTRAS FISICO/DIGITAL === */

        try(Connection connection = ConexionMySql.getConexion();
        PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setString(1, producto.getNombre());
            preparedStatement.setDouble(2, producto.getPrecio());
            preparedStatement.setInt(3, producto.getStock());
            preparedStatement.setString(4, producto.obtenerTipo());
            preparedStatement.setInt(5, producto.getCategoria().obtenerId());
            preparedStatement.setInt(6, producto.obtenerId());

            /* === INICIO EXTRAS FISICO/DIGITAL
            asignarParametrosExtra(preparedStatement, producto, 6);
            preparedStatement.setInt(10, producto.obtenerId());
            FIN EXTRAS FISICO/DIGITAL === */

            preparedStatement.executeUpdate();
        }
    }

    /* === INICIO EXTRAS FISICO/DIGITAL
    private void asignarParametrosExtra(PreparedStatement ps, Producto producto, int indiceInicio) throws SQLException {
        if (producto instanceof ProductoFisico pf) {
            ps.setDouble(indiceInicio, pf.getPeso());
            ps.setInt(indiceInicio + 1, pf.getUbicacionPasillo());
            ps.setNull(indiceInicio + 2, java.sql.Types.DOUBLE);
            ps.setNull(indiceInicio + 3, java.sql.Types.VARCHAR);
        } else if (producto instanceof ProductoDigital pd) {
            ps.setNull(indiceInicio, java.sql.Types.DOUBLE);
            ps.setNull(indiceInicio + 1, java.sql.Types.INTEGER);
            ps.setDouble(indiceInicio + 2, pd.getTamanoMB());
            ps.setString(indiceInicio + 3, pd.getFormatoArchivo());
        }
    }
    FIN EXTRAS FISICO/DIGITAL === */



    @Override
    public void eliminarProducto(int idProducto) throws SQLException {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try(Connection connection = ConexionMySql.getConexion();
            PreparedStatement preparedStatement = connection.prepareStatement(sql)){
            preparedStatement.setInt(1, idProducto);
            preparedStatement.executeUpdate();
        }

    }
}
