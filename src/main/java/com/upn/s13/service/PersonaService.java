package com.upn.s13.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.upn.s13.dto.PersonaDTO;
import com.upn.s13.model.Persona;
import com.upn.s13.repository.PersonaRepository;


@Service
public class PersonaService {

	@Autowired
	private PersonaRepository repository;
	
	public PersonaDTO convertirDTO(Persona p) {
		PersonaDTO dto = new PersonaDTO();
		dto.setId(p.getId());
		dto.setNombre(p.getNombre());
		dto.setApellido(p.getApellido());
		dto.setFec_nac(p.getFec_nac());
		dto.setSueldo(p.getSueldo());
		return dto;
	}
	
	public List<PersonaDTO> listar(){		
		List<Persona> lista = repository.findAll();
		return lista.stream()
				.map(this::convertirDTO)
				.collect(Collectors.toList());
	}
	
	public Persona getPersona(int id) {		
		Persona p = repository.findById(id).orElse(null);		
		return p;
	}
	
	public Persona savePersona(Persona p) {
		return repository.save(p);
	}
	
	public void deletePersona(int id) {
		repository.deleteById(id);
	}
	

	public List<PersonaDTO> buscarPorNombreJPQL(String nombre) {
		List<Persona> lista = repository.buscarPorNombreJPQL(nombre);
		return lista.stream()
				.map(this::convertirDTO)
				.collect(Collectors.toList());
	}
	
	public List<PersonaDTO> buscarPorNombreSQL(String nombre) {
		List<Persona> lista = repository.buscarPorNombreSQL(nombre);
		return lista.stream()
				.map(this::convertirDTO)
				.collect(Collectors.toList());
	}
}