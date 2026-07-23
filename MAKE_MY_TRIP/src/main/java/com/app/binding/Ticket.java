package com.app.binding;

public class Ticket {
	

	private Integer ticketNum;
	private String name;
	private String email;
	private String from;
	private String to;
	private String trainNum;
	private String doj;
	private String status;
	
	public Ticket() {
		// TODO Auto-generated constructor stub
	}

	public Ticket(Integer ticketNum, String name, String email, String from, String to, String trainNum, String doj,
			String status) {
		super();
		this.ticketNum = ticketNum;
		this.name = name;
		this.email = email;
		this.from = from;
		this.to = to;
		this.trainNum = trainNum;
		this.doj = doj;
		this.status = status;
	}

	public Integer getTicketNum() {
		return ticketNum;
	}

	public void setTicketNum(Integer ticketNum) {
		this.ticketNum = ticketNum;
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

	public String getDoj() {
		return doj;
	}

	public void setDoj(String doj) {
		this.doj = doj;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Ticket [ticketNum=" + ticketNum + ", name=" + name + ", email=" + email + ", from=" + from + ", to="
				+ to + ", trainNum=" + trainNum + ", doj=" + doj + ", status=" + status + "]";
	}

	
	
	
	

}
