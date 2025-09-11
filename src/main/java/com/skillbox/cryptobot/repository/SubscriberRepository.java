package com.skillbox.cryptobot.repository;

import com.skillbox.cryptobot.entity.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {
    boolean existsByChatId(Long chatId);

    Optional<Subscriber> findSubscriberByChatId(Long chatId);

    List<Subscriber> findSubscribersByPriceGreaterThan(double currentPrice);
}
