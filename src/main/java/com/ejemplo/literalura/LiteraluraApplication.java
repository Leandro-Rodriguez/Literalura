package com.ejemplo.literalura;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.ejemplo.literalura.controller.ConsolaController;

@SpringBootApplication
public class LiteraluraApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(LiteraluraApplication.class, args);
		ConsolaController consola = context.getBean(ConsolaController.class);
		consola.iniciar();
	}
}