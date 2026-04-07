package com.sprycodingtest.ticketbookingsystem.scheduler;

import com.sprycodingtest.ticketbookingsystem.entity.Hold;
import com.sprycodingtest.ticketbookingsystem.entity.Seat;
import com.sprycodingtest.ticketbookingsystem.repository.HoldRepository;
import com.sprycodingtest.ticketbookingsystem.repository.SeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
@EnableScheduling
class HoldExpiryScheduler {

    @Autowired
    private HoldRepository holdRepo;
    @Autowired
    private SeatRepository seatRepo;

    @Scheduled(fixedRate = 60000)
    public void cleanup() {

        for (Hold h : holdRepo.findAll()) {
            if (h.getExpiryTime().isBefore(LocalDateTime.now())) {

                List<Long> ids = Arrays.stream(h.getSeatIds().split(","))
                        .map(String::trim)
                        .map(Long::parseLong)
                        .collect(Collectors.toList());

                List<Seat> seats = seatRepo.lockSeats(ids, h.getEventId());

                for (Seat s : seats) {
                    s.setHeld(false);
                }

                seatRepo.saveAll(seats);
                holdRepo.delete(h);
            }
        }
    }
}