package com.TiendaVideojuegos.GalaxyGame.Modelo;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name= "usuario")
public class MUsuario {

    //Atributos
    @Id
    @Column(name = "id_usuario", length = 15, nullable = false)
    Integer Id_Usuario;
    @Column(name = "nombre", length = 25, nullable = false)
    String Nombre;
    @Column(name = "correo", length = 40, nullable = false)
    String correo;
    @Column(name = "contraseña", length = 15, nullable = false)
    String contraseña;
    @Column(name = "rol", length = 15, nullable = false)
    String rol;

    //relaciones

    @OneToMany(mappedBy = "mUsuario")
    @JsonManagedReference
    List<MCompra> mCompras;

    //constructores

    public MUsuario(Integer id_Usuario, String nombre, String correo, String contraseña, String rol) {
        Id_Usuario = id_Usuario;
        Nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
        this.rol = rol;
    }

    //Encapsular

    public Integer getId_Usuario() {
        return Id_Usuario;
    }

    public void setId_Usuario(Integer id_Usuario) {
        Id_Usuario = id_Usuario;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String nombre) {
        Nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContraseña() {
        return contraseña;
    }

    public void setContraseña(String contraseña) {
        this.contraseña = contraseña;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
