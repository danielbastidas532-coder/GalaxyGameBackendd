package com.TiendaVideojuegos.GalaxyGame.Controlador;

import com.TiendaVideojuegos.GalaxyGame.Modelo.MUsuario;
import com.TiendaVideojuegos.GalaxyGame.Servicio.SUsuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
//Origen
@CrossOrigin(origins = "*")
public class CUsuario {
    @Autowired
    SUsuario sUsuario; //SUsuario sUsuario=new SUsuario();

    //Adicionar usuario
    @PostMapping
    public ResponseEntity<?> adicionarRegistroUsuario(@RequestBody MUsuario mUsuario) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(this.sUsuario.adicionarRegistroUsuario(mUsuario));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Consulta general usuario
    @GetMapping
    public ResponseEntity<?> consultaGeneralUsuario() throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sUsuario.consultarRegistroUsuario());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //consulta general usuario por llave primaria
    @GetMapping("/{id_usuario}")
    public ResponseEntity<?> consultaIndividualID(@PathVariable Integer id_usuario) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sUsuario.consultaIndividualID(id_usuario));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //consulta individual usuario por nombre
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<?> consultaIndividualNombre(@PathVariable String nombre) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sUsuario.consultaIndividualNombre(nombre));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Modificar registro cliente
    @PutMapping("/{id_usuario}")
    public ResponseEntity<?> modificarCliente(@PathVariable String id_usuario, @RequestBody MUsuario mUsuario){
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sUsuario.modificarUsuario(id_usuario,mUsuario));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }

    //Eliminar registro usuario
    @DeleteMapping("/{id_usuario}")
    public ResponseEntity<?> eliminarUsuario(@PathVariable String id_usuario) throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sUsuario.eliminarUsuario(id_usuario));
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
