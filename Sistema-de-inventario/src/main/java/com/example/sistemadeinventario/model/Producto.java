package com.example.sistemadeinventario.model;

public abstract class Producto implements Identificable{
    private int idProducto;
    private String nombre;
    private Double precio;
    private int stock;
    private Categoria categoria;

    public Producto(Categoria categoria, int idProducto, String nombre, Double precio, int stock) {
        this.categoria = categoria;
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Error, la categoría no puede ser nula");
        }else {
            this.categoria = categoria;
        }
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        if(idProducto <=0){
            throw new IllegalArgumentException("Error, el id del producto no puede ser menor a cero");
        }else{
            this.idProducto = idProducto;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("Error, el nombre no puede estar vacio");
        }else{
            this.nombre = nombre;
        }
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        if(precio == null || precio <= 0){
            throw new IllegalArgumentException("Error, el precio no puede ser menor o igual a cero");
        }else{
            this.precio = precio;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if(stock < 0){
            throw new IllegalArgumentException("Error, el stock no puede ser menor a cero");
        }else{
            this.stock = stock;
        }
    }

    public abstract String obtenerTipo();

    public abstract double calcularValorInventario();


    @Override
    public int obtenerId() {
        return idProducto;
    }
}
