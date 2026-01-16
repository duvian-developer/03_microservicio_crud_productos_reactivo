package com.example.demo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;

import controller.ProductosController;
import model.Producto;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;
import service.ProductosService;

@SpringBootTest
class ApplicationTests {

	@Autowired
	ProductosController productosController;

	@Autowired
	ProductosService ProductosService;

	@Test
	void testProductos() {
		ResponseEntity<Flux<Producto>> response = productosController.productos();
		StepVerifier.create(response.getBody()).expectNextMatches(p->p.getNombreProducto()=="Leche").thenCancel();
	}

	@Test
	void testProductosCategoria(){
		ResponseEntity<Flux<Producto>> response = productosController.productosCategoria("Alimentación");
		StepVerifier.create(response.getBody()).expectNextMatches(p->p.getNombreProducto().equals("Azucar"))
		.expectNextMatches(p->p.getNombreProducto().equals("Leche"))
		.expectNextMatches(p->p.getNombreProducto().equals("Huevos")).verifyComplete();
	}

	@Test
	void testEliminarProductos(){		
		StepVerifier.create(ProductosService.eliminaProducto(103))
		.expectNextMatches(p->p.getNombreProducto().equals("Mesa")).verifyComplete();
	}

	@Test
	void testAltaProducto(){
		Producto producto = new Producto(250, "ptest", "cat1",10,2);
		StepVerifier.create(ProductosService.altaProducto(producto)).expectComplete().verify();

	}

}
