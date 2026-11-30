package com.bidstorm.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "room_participants",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"auction_id", "user_id"})
        }
)
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class RoomParticipant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "auction_id",nullable = false)
    private Auction auction;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @Column(nullable = false,precision = 12,scale = 2)
    private BigDecimal feePaid;

    @CreationTimestamp
    @Column(nullable = false,updatable = false)
    private LocalDateTime joinedAt;
}
