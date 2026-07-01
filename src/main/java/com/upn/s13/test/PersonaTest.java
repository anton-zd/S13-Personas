package com.upn.s13.test;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.WebApplicationType;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ApplicationContext;

import com.upn.s13.S13PersonasApplication;
import com.upn.s13.dto.PersonaDTO;
import com.upn.s13.model.Persona;
import com.upn.s13.service.PersonaService;

public class PersonaTest {

	public static void main(String[] args) {

		ApplicationContext context = new SpringApplicationBuilder(S13PersonasApplication.class)
				.web(WebApplicationType.NONE)
				.run(args);
		
		PersonaService service = context.getBean(PersonaService.class);

		System.out.println();
		System.out.println("===== LISTADO INICIAL =====");
		listar(service);

		Persona p1 = new Persona();
		p1.setNombre("Daniel");
		p1.setApellido("Perez");
		p1.setFec_nac(LocalDate.of(1995, 5, 10));
		p1.setSueldo(2500);
		service.savePersona(p1);

		Persona p2 = new Persona();
		p2.setNombre("Maria");
		p2.setApellido("Lopez");
		p2.setFec_nac(LocalDate.of(1998, 8, 20));
		p2.setSueldo(3200);
		service.savePersona(p2);

		Persona p3 = new Persona();
		p3.setNombre("Carlos");
		p3.setApellido("Ramirez");
		p3.setFec_nac(LocalDate.of(1990, 3, 15));
		p3.setSueldo(4100);
		service.savePersona(p3);

		System.out.println();
		System.out.println("===== LISTADO DESPUÉS DE INSERTAR =====");
		listar(service);

		Persona personaModificar = service.getPersona(p1.getId());

		if (personaModificar != null) {
			personaModificar.setNombre("Juan Carlos");
			personaModificar.setSueldo(2800);
			service.savePersona(personaModificar);
		}

		System.out.println();
		System.out.println("===== LISTADO DESPUÉS DE MODIFICAR =====");
		listar(service);
		service.deletePersona(p2.getId());

		System.out.println();
		System.out.println("===== LISTADO DESPUÉS DE ELIMINAR =====");
		listar(service);

		System.out.println();
		System.out.println("===== BÚSQUEDA JPQL POR NOMBRE =====");
		List<PersonaDTO> resultadoJPQL = service.buscarPorNombreJPQL("Juan");
		for (PersonaDTO dto : resultadoJPQL) {
			imprimir(dto);
		}

		System.out.println();
		System.out.println("===== BÚSQUEDA SQL POR NOMBRE =====");
		List<PersonaDTO> resultadoSQL = service.buscarPorNombreSQL("Carlos");
		for (PersonaDTO dto : resultadoSQL) {
			imprimir(dto);
		}

		System.exit(0);
	}

	private static void listar(PersonaService service) {
		List<PersonaDTO> lista = service.listar();

		for (PersonaDTO dto : lista) {
			imprimir(dto);
		}
	}

	private static void imprimir(PersonaDTO dto) {
		System.out.println(
			dto.getId() + " - " +
			dto.getNombre() + " " +
			dto.getApellido() + " - " +
			dto.getFec_nac() + " - " +
			dto.getSueldo()
		);
	}
}