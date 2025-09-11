package com.skillbox.cryptobot.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

@Data
@Entity
@Table(name = "Subscribers")
public class Subscriber {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID uuid;

    @Column(name = "chat_id")
    private Long chatId;

    @Column(name = "price")
    private Double price;
}
