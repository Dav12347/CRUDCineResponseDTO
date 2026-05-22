package com.mx.Cine.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Cine.dominio.Cine;


public interface ICineDao extends JpaRepository<Cine, Integer> {
	
	
	//metodo personalizado que nos deje buscar peliculas por nombre
	//
	List<Cine> findByPelicula(String pelicula);

	

}
