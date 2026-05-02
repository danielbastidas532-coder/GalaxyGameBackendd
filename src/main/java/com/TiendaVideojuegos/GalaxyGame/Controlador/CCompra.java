package com.TiendaVideojuegos.GalaxyGame.Controlador;


import com.TiendaVideojuegos.GalaxyGame.Servicio.SColeccionJuego;
import com.TiendaVideojuegos.GalaxyGame.Servicio.SCompra;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/compra")
//Origen
@CrossOrigin(origins = "*")
public class CCompra {
    @Autowired
    SCompra sCompra; //SCompra sCompra=new SCompra();

    //Consulta general compra
    @GetMapping
    public ResponseEntity<?> consultaGeneralCompra() throws Exception{
        try {
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(this.sCompra.consultarCompra());
        }catch (Exception error){
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(error.getMessage());
        }
    }
}
