package com.TiendaVideojuegos.GalaxyGame.Servicio;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Repositorio.IUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service

public class SUsuario {
    @Autowired
    IUsuario iUsuario;
    public SUsuario(IUsuario iUsuario) {this.iUsuario=iUsuario;}

    //adicionar usuario
    public MUsuario adicionarRegistroUsuario(MUsuario mUsuario) throws Exception{
        try{
            return iUsuario.save(mUsuario);
        }catch (Exception error){
            throw new Exception(error.getMessage());
            //adicionar un registro usuario
        }
    }

    //consulta general usuario
    public List<MUsuario> consultarRegistroUsuario() throws Exception {
        try{
            return iUsuario.findAll();
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //consulta individual usuario por llave primaria
    public MUsuario consultaIndividualID(Integer id_usuario) throws Exception{
        try{
            Optional<MUsuario> registroEncontrado=iUsuario.findById(id_usuario);
            if(registroEncontrado.isPresent())
                return registroEncontrado.get();
            else
                throw new Exception("usuario no registro");
        }catch (Exception error) {
            throw new Exception(error.getMessage());
        }
    }

    //consulta individual usuario por nombre
    public List<MUsuario> consultaIndividualNombre(String nombre) throws Exception{
        try {
            return iUsuario.findByNombre(nombre);
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //modificar registro usuario
    public MUsuario modificarUsuario(String id_usuario,MUsuario mUsuario ) throws Exception{
        try{
            Optional<MUsuario> registroEncontrado=iUsuario.findById(id_usuario);
            if(registroEncontrado.isPresent()){
                MUsuario registroNuevo=registroEncontrado.get();
                //Actualizar el registro al guardar
                registroNuevo.setId_Usuario(mUsuario.getId_Usuario());
                registroNuevo.setNombre(mUsuario.getNombre());
                registroNuevo.setCorreo(mUsuario.getCorreo());
                registroNuevo.setContraseña(mUsuario.getContraseña());
                registroNuevo.setRol(mUsuario.getRol());
                //Guardar registro en la base de datos a traves de los repositorios
                return iUsuario.save(registroNuevo);
            }else
                throw new Exception("No se puede modificar porque el usuario no esta registrado");
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }

    //Eliminar registro usuario
    public Boolean eliminarUsuario(String id_usuario) throws Exception{
        try {
            Optional<MUsuario> registroEncontrado=iUsuario.findById(id_usuario);
            if (registroEncontrado.isPresent()){
                iUsuario.deleteById(id_usuario);
                return true;
            }else {
                throw new Exception("No se puede eliminar porque el usuario no esta registrado");
            }
        }catch (Exception error){
            throw new Exception(error.getMessage());
        }
    }
}
