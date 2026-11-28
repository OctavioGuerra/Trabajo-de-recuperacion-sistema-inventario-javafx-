package com.example.sistemadeinventario.model;

public class ProductoDigital extends Producto{
    private String urlProducto;
    private double tamanoMB;

    public ProductoDigital(Categoria categoria, int idProducto, String nombre, Double precio, int stock, double tamanoMB, String urlProducto) {
        super(categoria, idProducto, nombre, precio, stock);
        this.tamanoMB = tamanoMB;
        this.urlProducto = urlProducto;
    }

    public double getTamanoMB() {
        return tamanoMB;
    }

    public void setTamanoMB(double tamanoMB) {
        if(tamanoMB <=0){
            throw new IllegalArgumentException("Error, el tamaño en MB no puede ser menor o igual a cero");
        }else{
            this.tamanoMB = tamanoMB;
        }
    }

    public String getUrlProducto() {
        return urlProducto;
    }

    public void setUrlProducto(String urlProducto) {
        if(urlProducto.isBlank()|| urlProducto==null){
            throw new IllegalArgumentException("Error, la Url del producto no puede ser nula o vacia");
        }else{
            this.urlProducto = urlProducto;
        }
    }

    @Override
    public double calcularValorInventario() {
        return 0.0;
    }

    @Override
    public String obtenerTipo() {
        return "Digital";
    }
}
