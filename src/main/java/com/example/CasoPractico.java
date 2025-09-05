package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CasoPractico {
	// Este es el método main, el punto de inicio de cualquier programa en Java
	// Aquí arranco mi aplicación Spring Boot

	public static void main(String[] args) {
		SpringApplication.run(CasoPractico.class, args);
	}
	// Con esta instrucción inicializo todo el contexto de Spring:
	// - Cargo las configuraciones necesarias
	// - Levanto el servidor embebido (como Tomcat)
	// - Inicio la aplicación con todos sus componentes listos para usarse

}
