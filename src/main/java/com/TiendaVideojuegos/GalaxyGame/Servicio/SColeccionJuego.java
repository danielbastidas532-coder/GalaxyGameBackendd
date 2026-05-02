package com.TiendaVideojuegos.GalaxyGame.Servicio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MColeccionJuego;
import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IColeccionJuego;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class SColeccionJuego {

    @Autowired
    IColeccionJuego iColeccionJuego;
    public SColeccionJuego(IColeccionJuego iColeccionJuego) {this.iColeccionJuego=iColeccionJuego;}


    //adicionar coleccion
    public MColeccionJuego adicionarRegistroColeccion(MColeccionJuego mColeccionJuego) throws Exception{
        try{
            return iColeccionJuego.save(mColeccionJuego);
        }catch (Exception error){
            throw new Exception(error.getMessage());
            //adicionar un registro coleccion
        }
    }

    //consulta general coleccion
    public List<MColeccionJuego> consultarRegistroColeccion() throws Exception {
        try{
            return iColeccionJuego.findAll();
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }


    //consulta individual coleccion por llave primaria
    public MColeccionJuego consultaIndividualID(String id_coleccion) throws Exception{
        try{
            Optional<MColeccionJuego> registroEncontrado=iColeccionJuego.findById(id_coleccion);
            if(registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("coleccion no registra");
        }catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    //consulta individual coleccion por nombre
    public List<MColeccionJuego> consultaIndividualNombre(String nombrecoleccion) throws Exception{
        try {
            return iColeccionJuego.findByNomColeccionJuego(nombrecoleccion);
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //modificar registro coleccion
    public MColeccionJuego modificarColeccion(String id_coleccion,MColeccionJuego mColeccionJuego ) throws Exception{
        try{
            Optional<MColeccionJuego> registroEncontrado=iColeccionJuego.findById(id_coleccion);
            if(registroEncontrado.isPresent()){
                MColeccionJuego registroNuevo=registroEncontrado.get();
                //Actualizar el registro al guardar
                registroNuevo.setId_coleccion(mColeccionJuego.getId_coleccion());
                registroNuevo.setNombreColeccion(mColeccionJuego.getNombreColeccion());
                registroNuevo.setDescripcionColeccion(mColeccionJuego.getDescripcionColeccion());
                registroNuevo.setGeneroColeccion(mColeccionJuego.getGeneroColeccion());
                //Guardar registro en la base de datos a traves de los repositorios
                return iColeccionJuego.save(registroNuevo);
            }else
                throw new Exception("No se puede modificar porque la coleccion no esta registrado");
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }


    //Eliminar registro coleccion
    public Boolean eliminarColeccion(String id_coleccion) throws Exception{
        try {
            Optional<MColeccionJuego> registroEncontrado=iColeccionJuego.findById(id_coleccion);
            if (registroEncontrado.isPresent()){
                iColeccionJuego.deleteById(id_coleccion);
                return true;
            }else {
                throw new Exception("No se puede eliminar porque la coleccion no esta registrada");
            }
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
