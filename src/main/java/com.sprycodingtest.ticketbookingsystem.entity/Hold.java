package com.sprycodingtest.ticketbookingsystem.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Hold {
    @Id
    private String holdId;
    private Long eventId;
    private Long userId;
    private String seatIds;
    private LocalDateTime expiryTime;
}

