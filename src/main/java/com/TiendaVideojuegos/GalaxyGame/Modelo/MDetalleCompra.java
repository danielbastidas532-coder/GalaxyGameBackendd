package com.TiendaVideojuegos.GalaxyGame.Modelo;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.lang.ref.Reference;

@Entity
@Table(name = "detallecompra")
public class MDetalleCompra {
    @Id
    @Column(name = "id_detalle", length = 15, nullable = false)
    Integer Id_Detalle;
    @Column(name = "id_compra",length = 15,nullable = false)
    Integer Id_compra;
    @Column(name = "id_videojuego", length = 15, nullable = false)
    Integer Id_videojuego;
    @Column(name = "id_coleccion", length = 15,nullable = false)
    Integer Id_coleccion;
    @Column(name = "precio", length = 6,nullable = false)
    Number precio;
    @Column(name = "cantidad", length = 50,nullable = false)
    Integer cantidad;

    //Relaciones

    @ManyToOne
    @JoinColumn(name = "PKcompra", referencedColumnName = "id_compra")
    MCompra mCompra;

    @ManyToOne
    @JoinColumn(name = "PKvideojuego", referencedColumnName = "id_videojuego")
    MVideojuego mVideojuego;

    @ManyToOne
    @JoinColumn(name = "PKcoleccionjuego", referencedColumnName = "id_coleccion")
    MColeccionJuego mColeccionJuego;

    //Constructor


    public MDetalleCompra(Integer id_Detalle, Integer id_compra, Integer id_videojuego, Integer id_coleccion, Number precio, Integer cantidad) {
        Id_Detalle = id_Detalle;
        Id_compra = id_compra;
        Id_videojuego = id_videojuego;
        Id_coleccion = id_coleccion;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    //Encapsulamiento


    public Integer getId_Detalle() {
        return Id_Detalle;
    }

    public void setId_Detalle(Integer id_Detalle) {
        Id_Detalle = id_Detalle;
    }

    public Integer getId_compra() {
        return Id_compra;
    }

    public void setId_compra(Integer id_compra) {
        Id_compra = id_compra;
    }

    public Integer getId_videojuego() {
        return Id_videojuego;
    }

    public void setId_videojuego(Integer id_videojuego) {
        Id_videojuego = id_videojuego;
    }

    public Integer getId_coleccion() {
        return Id_coleccion;
    }

    public void setId_coleccion(Integer id_coleccion) {
        Id_coleccion = id_coleccion;
    }

    public Number getPrecio() {
        return precio;
    }

    public void setPrecio(Number precio) {
        this.precio = precio;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
}





