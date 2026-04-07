package com.sprycodingtest.ticketbookingsystem.repository;

import com.sprycodingtest.ticketbookingsystem.entity.Hold;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HoldRepository extends JpaRepository<Hold, String> {}
