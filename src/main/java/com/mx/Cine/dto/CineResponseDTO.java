package com.mx.Cine.dto;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Data;

@Data
public class CineResponseDTO {
	
	
	private String sala;
	private String pelicula;
	private Double precio;
	
	
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private LocalDateTime fechaEstreno;

}
