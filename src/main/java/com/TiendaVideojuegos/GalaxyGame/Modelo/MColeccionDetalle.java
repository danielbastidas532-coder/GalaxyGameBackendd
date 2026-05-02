package com.TiendaVideojuegos.GalaxyGame.Modelo;


import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

@Entity
@Table(name = "colecciondetalle")
public class MColeccionDetalle {
    @Id
    @Column(name = "id_detallecoleccion", length = 15, nullable = false)
    Integer Id_DetalleColeccion;
    @Column(name = "id_coleccion", length = 15,nullable = false)
    Integer Id_coleccion;
    @Column(name = "id_videojuego", length = 15, nullable = false)
    Integer Id_videojuego;

    //Relaciones

    @ManyToOne
    @JoinColumn(name = "PKcoleccionjuego", referencedColumnName = "id_coleccion")
    MColeccionJuego mColeccionJuego;

    @ManyToOne
    @JoinColumn(name = "PKvideojuego", referencedColumnName = "id_videojuego")
    MVideojuego mVideojuego;

    //Constructor

    public MColeccionDetalle(Integer id_DetalleColeccion, Integer id_coleccion, Integer id_videojuego) {
        Id_DetalleColeccion = id_DetalleColeccion;
        Id_coleccion = id_coleccion;
        Id_videojuego = id_videojuego;
    }


    //Encapsulamiento


    public Integer getId_DetalleColeccion() {
        return Id_DetalleColeccion;
    }

    public void setId_DetalleColeccion(Integer id_DetalleColeccion) {
        Id_DetalleColeccion = id_DetalleColeccion;
    }

    public Integer getId_coleccion() {
        return Id_coleccion;
    }

    public void setId_coleccion(Integer id_coleccion) {
        Id_coleccion = id_coleccion;
    }

    public Integer getId_videojuego() {
        return Id_videojuego;
    }

    public void setId_videojuego(Integer id_videojuego) {
        Id_videojuego = id_videojuego;
    }
}
