package com.bruno.order_management_api;

import com.bruno.order_management_api.entity.Cliente;
import com.bruno.order_management_api.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class OrderManagementApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(OrderManagementApiApplication.class, args);
	}
//	@Bean
//	CommandLineRunner run(ClienteRepository clienteRepository) {
//		return args -> {
//			Cliente cliente = Cliente.builder()
//					.nome("Bruno")
//					.email("bruno@email.com")
//					.telefone("11999999999")
//					.build();
//
//			clienteRepository.save(cliente);
//		};
//	}

}
