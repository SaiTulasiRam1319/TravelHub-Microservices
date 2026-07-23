package com.app.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.app.binding.Passenger;
import com.app.binding.Ticket;

@Service
public class MakeMyTripService {
	
	@Value("${booking.api.url}")
	String apiUrl;
	
	@Autowired
	private RestTemplate t = null;
	
	public Ticket bookTicket(Passenger passenger)
	{
		
		// RestTemplate t = new RestTemplate();
		
		ResponseEntity<Ticket> p = t.postForEntity(apiUrl+"/irctc/book", passenger, Ticket.class);
		
		
		
		@Nullable
		Ticket b = p.getBody();
		
		System.out.println("Response Body = " + b);
		
		
		return b;
	}
	
	
	public List<Ticket> getAllTickets()
	{
		RestTemplate t = new RestTemplate();
		
		ResponseEntity<Ticket[]> p = t.getForEntity(apiUrl+"/irctc/view", Ticket[].class);
		
		Ticket[] b = p.getBody();
		
		if(b==null)
		{
			return new ArrayList<>();
		}
		return Arrays.asList(b);
	}

	
	
	
	
}
