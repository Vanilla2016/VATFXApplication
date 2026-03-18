package com.wds.vatui.vat;

import javafx.application.Application;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class VATApplication {

	public static void main(String[] args) {
		//SpringApplication.run(VATApplication.class, args);
		Application.launch(VATFXApplication.class, args);
	}
}
