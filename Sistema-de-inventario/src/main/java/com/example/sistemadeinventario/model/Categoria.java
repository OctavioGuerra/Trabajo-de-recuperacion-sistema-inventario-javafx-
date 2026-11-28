package com.example.sistemadeinventario.model;

public class Categoria implements Identificable {
    private int idCategoria;
    private String nombreCategoria;

    public Categoria(int idCategoria, String nombreCategoria) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        if(idCategoria <= 0){
            throw new IllegalArgumentException("Error, el id de la categoria no puede ser menor a cero o nulo");
        }else {
            this.idCategoria = idCategoria;
        }
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        if(nombreCategoria.isBlank() || nombreCategoria ==null){
            throw new IllegalArgumentException("Error, el nombre de la categoria no puede estar vacio ni ser nulo");
        }else {
            this.nombreCategoria = nombreCategoria;
        }
    }

    @Override
    public String toString() {
        return "Categoria{" +
                "nombreCategoria='" + nombreCategoria + '\'' +
                '}';
    }

    @Override
    public int obtenerId() {
        return idCategoria;
    }
}