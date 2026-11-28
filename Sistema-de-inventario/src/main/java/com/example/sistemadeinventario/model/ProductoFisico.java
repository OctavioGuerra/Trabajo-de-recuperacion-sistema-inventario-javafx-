package com.example.sistemadeinventario.model;

public class ProductoFisico extends Producto{
    private int ubicacionPasillo;
    private double peso;

    public ProductoFisico(Categoria categoria, int idProducto, String nombre, Double precio, int stock, double peso, int ubicacionPasillo) {
        super(categoria, idProducto, nombre, precio, stock);
        this.peso = peso;
        this.ubicacionPasillo = ubicacionPasillo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if(peso <=0){
            throw new IllegalArgumentException("Error, el peso no puede ser menor o igual a cero");
        }
        this.peso = peso;
    }

    public int getUbicacionPasillo() {
        return ubicacionPasillo;
    }

    public void setUbicacionPasillo(int ubicacionPasillo) {
        if(ubicacionPasillo < 0){
            throw new IllegalArgumentException("Error, el pasillo designado del producto no puede ser negativo");
        }else {
            this.ubicacionPasillo = ubicacionPasillo;
        }
    }

    @Override
    public double calcularValorInventario() {
        return getPrecio()*getStock();
    }

    @Override
    public String obtenerTipo() {
        return "Fisico";
    }
}
