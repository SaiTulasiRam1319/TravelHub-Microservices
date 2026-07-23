package com.app.service;

import java.util.Collection;
import java.util.List;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.app.entity.Passenger;
import com.app.entity.Ticket;
import com.app.repo.IrctcRepo;

@Service
public class IrctcServiceImple implements IrctcService
{

	private IrctcRepo irctcRepo=null;

	
	public IrctcServiceImple(IrctcRepo irctcRepo) {
		
		this.irctcRepo = irctcRepo;
	}

	public Ticket bookTicket(Passenger passenger) {
	
        Ticket t = new Ticket();
		
		BeanUtils.copyProperties(passenger, t);
		
		Random r = new Random();
		
		Integer id = r.nextInt(100)+1;
		
		t.setTicketNum(id);
		t.setStatus("Booked");
		
		Ticket s = irctcRepo.save(t);
		
		return s;

	}

	@Override
	public Collection<Ticket> getAllTickets() {
		
		List<Ticket> a = irctcRepo.findAll();
		return a;
	}

}
