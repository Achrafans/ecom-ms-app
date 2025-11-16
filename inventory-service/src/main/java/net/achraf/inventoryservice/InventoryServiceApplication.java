package net.achraf.inventoryservice;

import net.achraf.inventoryservice.dao.ProductRepository;
import net.achraf.inventoryservice.entities.Product;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ProductRepository productRepository){
		return args -> {
			productRepository.save(Product.builder()
					.name("Smartphone")
					.price(2500)
					.quantity(10)
					.build());

			productRepository.save(Product.builder()
					.name("Printer")
					.price(1200)
					.quantity(25)
					.build());

			productRepository.save(Product.builder()
					.name("Machine")
					.price(3600)
					.quantity(5)
					.build());
		};
	}

}
