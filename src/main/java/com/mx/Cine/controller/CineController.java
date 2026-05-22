package com.mx.Cine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Cine.dto.CineRequestDTO;
import com.mx.Cine.service.CineService;



@RestController
@RequestMapping("cine")
public class CineController {

	
	      @Autowired
	      private CineService service;
	
	
	  @GetMapping
	    public ResponseEntity<?> listar(){
	        return ResponseEntity.ok(service.listar());
	    }

	    @PostMapping
	    public ResponseEntity<?> guardar(@RequestBody CineRequestDTO dto){
	        return ResponseEntity.status(201).body(service.guardar(dto));
	    }

	    @GetMapping("/{id_Boleto}")
	    public ResponseEntity<?> buscar(@PathVariable int id_Boleto){
	        return ResponseEntity.ok(service.buscar(id_Boleto));
	    }
	    
	    @PutMapping("/{id_Boleto}")
	    public ResponseEntity<?> editar(@PathVariable int id_Boleto, @RequestBody
	    CineRequestDTO dto){

	        return ResponseEntity.ok(service.editar(id_Boleto, dto));
	    }

	    @DeleteMapping("/{id_Boleto}")
	    public ResponseEntity<?> eliminar(@PathVariable int id_Boleto){
	        service.eliminar(id_Boleto);
	        return ResponseEntity.noContent().build();
	    }
	    @GetMapping("/pelicula/{pelicula}")
	    public ResponseEntity<?> buscar(@PathVariable String pelicula){
	        return ResponseEntity.ok(service.buscarPelicula(pelicula));
	}
}

