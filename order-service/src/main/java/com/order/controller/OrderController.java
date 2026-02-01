package com.order.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/order")
public class OrderController {
	
	@GetMapping("/{id}")
	public Mono<String> getOrder(@PathVariable String id){
		return Mono.just("Order with Id : " + id);
	}

}
