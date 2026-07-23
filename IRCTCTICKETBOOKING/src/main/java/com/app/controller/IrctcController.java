package com.app.controller;

import java.util.Collection;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Passenger;
import com.app.entity.Ticket;
import com.app.service.IrctcService;

@RestController
@RequestMapping("/irctc")
public class IrctcController {

	
	private IrctcService irctcService=null;

	public IrctcController(IrctcService irctcService) {
		
		this.irctcService = irctcService;
	}
	
	@PostMapping("/book")
	public Ticket bookTicket(@RequestBody  Passenger passenger)
	{
	
		Ticket t = irctcService.bookTicket(passenger);
		
		return t;
		
	}
	
	@GetMapping("/view")
	public Collection<Ticket> getAllTickets()
	{
		Collection<Ticket> c = irctcService.getAllTickets();
		return c;
	}
	
	
	
	
	
	
	
	
	
	
}


