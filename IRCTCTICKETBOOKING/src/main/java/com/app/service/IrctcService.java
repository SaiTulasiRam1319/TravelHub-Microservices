package com.app.service;

import java.util.Collection;

import com.app.entity.Passenger;
import com.app.entity.Ticket;

public interface IrctcService {
	
	public Ticket bookTicket(Passenger passenger);

	public Collection<Ticket>  getAllTickets();

	
	
	
}
