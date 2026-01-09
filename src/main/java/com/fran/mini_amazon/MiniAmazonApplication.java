package com.fran.mini_amazon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.fran.mini_amazon.model.Producto;

import com.fran.mini_amazon.repository.ProductoRepository;



import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.context.annotation.Bean;
import org.springframework.boot.CommandLineRunner;
@SpringBootApplication
public class MiniAmazonApplication {

	public static void main(String[] args) {
		SpringApplication.run(MiniAmazonApplication.class, args);
	}


	@Bean
	public CommandLineRunner initData(ProductoRepository repository) {
		return (args) -> {


			if (repository.count() == 0) {
				// Producto 1: Laptop
				Producto p1 = new Producto(
						null,
						"MacBook Pro M3",
						"Chip M3 Pro, 18GB RAM, 512GB SSD. Potencia bruta para desarrolladores.",
						2499.99,
						10,
						"https://imgs.search.brave.com/lPV_MOuw9cFf7-OQsE9Qq1SOdmGWyIzYkUDb7_tKX1Q/rs:fit:500:0:1:0/g:ce/aHR0cHM6Ly9jZG4u/aWRlYWxvLmNvbS9m/b2xkZXIvUHJvZHVj/dC8yMDM0MzAvMC8y/MDM0MzAwODQvczEx/X3Byb2R1a3RiaWxk/X2dyb3NzL2FwcGxl/LW1hY2Jvb2stcHJv/LTE2LW0zLTIwMjMu/anBn                        " // URL Real
				);


				Producto p2 = new Producto(
						null,
						"Logitech MX Master 3S",
						"El mejor ratón para productividad. Silencioso y ergonómico.",
						99.90,
						50,
						"https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?q=80&w=1000&auto=format&fit=crop" // URL Real
				);


				Producto p3 = new Producto(
						null,
						"Sony WH-1000XM5",
						"Cancelación de ruido líder en la industria.",
						349.00,
						20,
						"https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?q=80&w=1000&auto=format&fit=crop"
				);

				repository.save(p1);
				repository.save(p2);
				repository.save(p3);

				System.out.println("--- DATOS CON IMÁGENES CARGADOS ---");
			}
		};
	}
}