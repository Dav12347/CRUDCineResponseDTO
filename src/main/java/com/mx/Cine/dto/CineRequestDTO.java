package com.mx.Cine.dto;

import lombok.Data;

@Data
public class CineRequestDTO {
	
	//Tu CineRequestDto sirve para recibir datos cuando el usuario manda información al backend.

//O sea:

//RequestDto → ENTRADA de datos.
//ResponseDto → SALIDA de datos.
	
	private String sala;
	private String pelicula;
	private Double precio;

}
