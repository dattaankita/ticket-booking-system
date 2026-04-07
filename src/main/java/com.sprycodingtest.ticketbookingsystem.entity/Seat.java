package com.sprycodingtest.ticketbookingsystem.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Seat {
    @Id
    @GeneratedValue
    private Long id;
    private Long eventId;
    private boolean booked;
    private boolean held;

    @Version
    private Long version;

}
