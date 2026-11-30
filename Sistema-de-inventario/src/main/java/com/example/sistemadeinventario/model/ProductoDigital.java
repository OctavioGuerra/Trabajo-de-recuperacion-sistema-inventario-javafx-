package com.example.sistemadeinventario.model;

public class ProductoDigital extends Producto{
    private String formatoArchivo;
    private double tamanoMB;

    public ProductoDigital(Categoria categoria, int idProducto, String nombre, Double precio, int stock, double tamanoMB, String formatoArchivo) {
        super(categoria, idProducto, nombre, precio, stock);
        this.tamanoMB = tamanoMB;
        this.formatoArchivo = formatoArchivo;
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

    public String getFormatoArchivo() {
        return formatoArchivo;
    }

    public void setFormatoArchivo(String formatoArchivo) {
        if(formatoArchivo == null || formatoArchivo.isBlank()){
            throw new IllegalArgumentException("Error, el formato del archivo del producto no puede ser nulo o vacio");
        }else{
            this.formatoArchivo = formatoArchivo;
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
