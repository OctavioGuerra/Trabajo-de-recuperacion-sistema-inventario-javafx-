package com.example.sistemadeinventario.model;

import java.util.Objects;

public class Categoria implements Identificable {
    private int idCategoria;
    private String nombreCategoria;
    private String descripcion;

    public Categoria(int idCategoria, String nombreCategoria, String descripcion) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        if (idCategoria <= 0) {
            throw new IllegalArgumentException("Error, el id de la categoria no puede ser menor a cero o nulo");
        } else {
            this.idCategoria = idCategoria;
        }
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        if (nombreCategoria == null || nombreCategoria.isBlank()) {
            throw new IllegalArgumentException("Error, el nombre de la categoria no puede estar vacio ni ser nulo");
        } else {
            this.nombreCategoria = nombreCategoria;
        }
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("Error, la descripcion de la categoria no puede estar vacia ni ser nula");
        } else {
            this.descripcion = descripcion;
        }
    }

    @Override
    public String toString() {
        return nombreCategoria;
    }

    @Override
    public int obtenerId() {
        return idCategoria;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Categoria categoria = (Categoria) o;
        return idCategoria == categoria.idCategoria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCategoria);
    }
}
