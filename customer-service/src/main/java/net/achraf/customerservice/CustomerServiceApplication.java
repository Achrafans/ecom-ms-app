package net.achraf.customerservice;

import net.achraf.customerservice.dao.CustomerRepository;
import net.achraf.customerservice.entities.Customer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CustomerServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(CustomerServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(CustomerRepository customerRepository){
		return args -> {
		customerRepository.save(new Customer(null, "John", "john@gmail.com"));
		customerRepository.save(Customer.builder().name("ash").email("ash@gmail.com").build());
		customerRepository.save(Customer.builder().name("med").email("med@gmail.com").build());


		};
	}

}
