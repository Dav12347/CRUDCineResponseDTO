package com.mx.Cine.dominio;


import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "CINE_DB")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Cine {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idBoleto;
	private String sala;
	private String pelicula;
	private Double precio;
	
	@CreationTimestamp
	private LocalDateTime fechaEstreno;

	
}