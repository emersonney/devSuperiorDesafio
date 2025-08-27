package com.devsuperior.desafio;

import com.devsuperior.desafio.entities.Order;
import com.devsuperior.desafio.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;
import java.util.Scanner;

@SpringBootApplication
public class DesafioApplication implements CommandLineRunner {

	@Autowired
	OrderService orderService;

	public static void main(String[] args) {

		SpringApplication.run(DesafioApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {

		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);

		System.out.println("Informe o codigo do pedido: ");
		Integer codeOrder = sc.nextInt();

		System.out.println("Informe o valor básico do pedido: ");
		double basicOrder = sc.nextDouble();

		System.out.println("Informe a porcentagem de desconto: ");
		double discountOrder = sc.nextDouble();

		Order order = new Order(codeOrder, basicOrder, discountOrder);
		double total = orderService.total(order);

		System.out.println("Pedido código = " + codeOrder);
		System.out.printf("Valor Total = %.2f%n" , total);

		sc.close();

	}
}
