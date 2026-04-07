package com.sprycodingtest.ticketbookingsystem.repository;

import com.sprycodingtest.ticketbookingsystem.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByUserIdAndEventIdAndStatus(Long userId, Long eventId, String status);
}
