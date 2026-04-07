package com.sprycodingtest.ticketbookingsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sprycodingtest.ticketbookingsystem.entity.Event;

public interface EventRepository extends JpaRepository<Event, Long> {
}
