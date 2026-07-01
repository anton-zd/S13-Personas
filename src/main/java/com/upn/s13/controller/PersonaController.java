package com.upn.s13.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.upn.s13.dto.PersonaDTO;
import com.upn.s13.model.Persona;
import com.upn.s13.service.PersonaService;

@Controller
@RequestMapping("/persona")
public class PersonaController {

	@Autowired
	private PersonaService service;

	@GetMapping({"", "/", "/index", "/listar"})
	public String index(Model model) {

		List<PersonaDTO> lista = service.listar();
		model.addAttribute("lista_persona", lista);
		
		return "persona/index";
	}

	@GetMapping("/ingresar")
	public String ingresar(Model model) {
		
		Persona p = new Persona();
		model.addAttribute("persona", p);
		return "persona/form-persona";
	}
	
	@PostMapping("/procesar")
	public String procesar(@Validated Persona p) {
		service.savePersona(p);
		return "redirect:/persona/listar";
	}

	@GetMapping("/modificar/{id}")
	public String modificar(Model model, @PathVariable("id") int id) {
		Persona p = service.getPersona(id);
		model.addAttribute("persona", p);
		return "persona/form-persona";
	}

	@GetMapping("/eliminar/{id}")
	public String eliminar(@PathVariable("id") int id) {
		service.deletePersona(id);
		return "redirect:/persona/listar";
	}

	
}