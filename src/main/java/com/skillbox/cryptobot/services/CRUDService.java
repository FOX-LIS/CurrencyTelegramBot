package com.skillbox.cryptobot.services;

import com.skillbox.cryptobot.dto.SubscriberDto;

import java.util.List;
import java.util.Optional;

public interface CRUDService<T> {
    Optional<SubscriberDto> getByChatId(Long chatId);

    Optional<Double> getPriceByChatId(Long chatId);

    List<T> getSubscribersByPriceGreaterThan(double currentPrice);

    void create(T item);

    boolean isExistsByChatId(Long chatId);

    void update(T item);
}
