package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.servlet.ModelAndView;

import com.app.binding.Passenger;
import com.app.binding.Ticket;
import com.app.service.MakeMyTripService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller

public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service=null;

	
	@GetMapping("/bookTicket")
	public ModelAndView index()
	{
		ModelAndView mav = new ModelAndView();
		
		mav.addObject("b", new Passenger());
		
		mav.setViewName("BookTicket");
		
		return mav;
	}
	
	
	@PostMapping("/book")
	 public ModelAndView bookTicket(@ModelAttribute("b") Passenger passenger)
	 {
		 System.out.println(passenger);
		 ModelAndView mav = new ModelAndView();
		 
		 Ticket t = service.bookTicket(passenger);
		 
		 if(t != null)
		 {
			 mav.addObject("sucMsg", "Ticket Booked Succesfully");
		 }
		 else
		 {
			 mav.addObject("errMsg", "Invalid Details Please Try Again");
		 }
		 
		 mav.addObject("b", new Passenger());
		 
		 mav.setViewName("BookTicket");
		 
		 return mav;
	 }
	 
	 @GetMapping("/tickets")
	 public ModelAndView getAllTickets()
	 {
		 ModelAndView mav = new ModelAndView();
		 
		 List<Ticket> a = service.getAllTickets();
		 mav.addObject("tickets", a);
		 mav.setViewName("ViewTicket");
		 return mav;
	 }
	 

}
