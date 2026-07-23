package com.app.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.Ticket;

public interface IrctcRepo extends JpaRepository<Ticket, Integer>{

}
