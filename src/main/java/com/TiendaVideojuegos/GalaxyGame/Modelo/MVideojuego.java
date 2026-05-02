package com.TiendaVideojuegos.GalaxyGame.Modelo;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "videojuego")

public class MVideojuego {
    @Id
    @Column(name = "id_videojuego", length = 15, nullable = false)
    Integer Id_videojuego;
    @Column(name = "titulo", length = 15, nullable = false)
    String Titulo;
    @Column(name = "descripcion", length = 150, nullable = false)
    String Descripcion;
    @Column(name = "precio", length = 4, nullable = false)
    Number precio;
    @Column(name = "stock", length = 250, nullable = false)
    Integer Stock;
    @Column(name = "plataforma", length = 20, nullable = false)
    String Plataforma;
    @Column(name = "genero", length = 25, nullable = false)
    String Genero;

    //Relaciones

    @OneToMany(mappedBy = "mVideojuego")
    @JsonManagedReference
    List<MColeccionDetalle> mColeccionDetalles;

    @OneToMany(mappedBy = "mVideojuego")
    @JsonManagedReference
    List<MDetalleCompra> mDetalleCompras;

    //Constructores

    public MVideojuego(Integer id_videojuego, String titulo, String descripcion, Number precio, Integer stock, String plataforma, String genero) {
        Id_videojuego = id_videojuego;
        Titulo = titulo;
        Descripcion = descripcion;
        this.precio = precio;
        Stock = stock;
        Plataforma = plataforma;
        Genero = genero;
    }


    //Encapsular


    public Integer getId_videojuego() {
        return Id_videojuego;
    }

    public void setId_videojuego(Integer id_videojuego) {
        Id_videojuego = id_videojuego;
    }

    public String getTitulo() {
        return Titulo;
    }

    public void setTitulo(String titulo) {
        Titulo = titulo;
    }

    public String getDescripcion() {
        return Descripcion;
    }

    public void setDescripcion(String descripcion) {
        Descripcion = descripcion;
    }

    public Number getPrecio() {
        return precio;
    }

    public void setPrecio(Number precio) {
        this.precio = precio;
    }

    public Integer getStock() {
        return Stock;
    }

    public void setStock(Integer stock) {
        Stock = stock;
    }

    public String getPlataforma() {
        return Plataforma;
    }

    public void setPlataforma(String plataforma) {
        Plataforma = plataforma;
    }

    public String getGenero() {
        return Genero;
    }

    public void setGenero(String genero) {
        Genero = genero;
    }
}
