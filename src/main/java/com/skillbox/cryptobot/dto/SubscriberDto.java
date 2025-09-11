package com.skillbox.cryptobot.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor
@Data
public class SubscriberDto {

    private UUID uuid;

    private Long chatId;

    private Double price;
}
