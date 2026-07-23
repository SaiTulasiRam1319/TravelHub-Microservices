package com.app.entity;

public class Passenger {

	private String name;
	private String email;
	private String doj;
	private String from;
	private String to;
	private String trainNum;
	
	public Passenger() {
		// TODO Auto-generated constructor stub
	}

	

	public Passenger(String name, String email, String doj, String from, String to, String trainNum) {
		super();
		this.name = name;
		this.email = email;
		this.doj = doj;
		this.from = from;
		this.to = to;
		this.trainNum = trainNum;
	}



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDoj() {
		return doj;
	}

	public void setDoj(String doj) {
		this.doj = doj;
	}

	public String getFrom() {
		return from;
	}

	public void setFrom(String from) {
		this.from = from;
	}

	public String getTo() {
		return to;
	}

	public void setTo(String to) {
		this.to = to;
	}

	
	public String getTrainNum() {
		return trainNum;
	}



	public void setTrainNum(String trainNum) {
		this.trainNum = trainNum;
	}



	@Override
	public String toString() {
		return "Passenger [name=" + name + ", email=" + email + ", doj=" + doj + ", from=" + from + ", to=" + to
				+ ", trainNum=" + trainNum + "]";
	}
	
	
	
	
}
