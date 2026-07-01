package com.upn.s13.dto;

import java.time.LocalDate;

public class PersonaDTO {

	private int id;
	private String nombre;
	private String apellido;
	private LocalDate fec_nac;
	private double sueldo;

	public PersonaDTO() {
	}

	public PersonaDTO(int id, String nombre, String apellido, LocalDate fec_nac, double sueldo) {
		this.id = id;
		this.nombre = nombre;
		this.apellido = apellido;
		this.fec_nac = fec_nac;
		this.sueldo = sueldo;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public LocalDate getFec_nac() {
		return fec_nac;
	}

	public void setFec_nac(LocalDate fec_nac) {
		this.fec_nac = fec_nac;
	}

	public double getSueldo() {
		return sueldo;
	}

	public void setSueldo(double sueldo) {
		this.sueldo = sueldo;
	}
}