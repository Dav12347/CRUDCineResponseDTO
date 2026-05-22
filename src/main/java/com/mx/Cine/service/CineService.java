package com.mx.Cine.service;

	import org.springframework.stereotype.Service;
	import com.mx.Cine.dao.ICineDao;
	import com.mx.Cine.dominio.Cine;
	import com.mx.Cine.dto.CineRequestDTO;
	import com.mx.Cine.dto.CineResponseDTO;
	import org.modelmapper.ModelMapper;
	import java.util.List;
	import org.springframework.beans.factory.annotation.Autowired;

	
@Service	
public class CineService {
	

	    @Autowired
	    private ICineDao dao;

	    @Autowired
	    private ModelMapper mapper;

	    // LISTAR
	    public List<CineResponseDTO> listar() {

	        /*
	         * stream() convierte la lista en flujo de datos
	         * map() transforma cada objeto
	         * mapper.map() convierte Entity -> DTO
	         * toList() convierte nuevamente a lista
	         */

	        return dao.findAll().stream()
	                .map(p -> mapper.map(
	                        p,
	                        CineResponseDTO.class)).toList();
	    }

	    // GUARDAR
	    public CineResponseDTO guardar(CineRequestDTO dto) {

	        // DTO -> Entity
	        Cine entidad = mapper.map( dto,Cine.class);        
	        // Guardar en BD
	        Cine guardado = dao.save(entidad);

	        // Entity -> ResponseDTO
	        return mapper.map(guardado,CineResponseDTO.class);
	    }
	    
	    
	    public CineResponseDTO buscar(int id_Boleto){
	        Cine c = dao.findById(id_Boleto)
	            .orElseThrow(() -> new RuntimeException("Boleto no encontrado"));

	        return mapper.map(c, CineResponseDTO.class);
	    }

	    public CineResponseDTO editar(int id_Boleto, CineRequestDTO dto){

	        Cine c = dao.findById(id_Boleto)
	            .orElseThrow(() -> new RuntimeException("Boleto no encontrado."));

	        c.setSala(dto.getSala());
	        c.setPelicula(dto.getPelicula());
	        c.setPrecio(dto.getPrecio());
	        
	        Cine update = dao.save(c);

	        return mapper.map(update, CineResponseDTO.class);
	    }
	    	public void eliminar(int id_Boleto) {
	    		
	    		Cine p = dao.findById(id_Boleto)
	    				.orElseThrow(() -> new RuntimeException("boleto no encontrado"));
	    		
	    		dao.delete(p);
	    	}
	    	
	    	public List<CineResponseDTO> buscarPelicula(String pelicula){
	    		List<Cine> peliculas = dao.findByPelicula(pelicula);
	            return peliculas.stream().map(p-> mapper.map(p, CineResponseDTO.class)).toList();
	        }
	    }
	


