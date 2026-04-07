package com.sprycodingtest.ticketbookingsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Booking {
    @Id
    @GeneratedValue
    private Long id;
    private Long eventId;
    private Long userId;
    private String seatIds;
    private String status;
}