package com.skillbox.cryptobot.services;

import com.skillbox.cryptobot.dto.SubscriberDto;
import com.skillbox.cryptobot.entity.Subscriber;
import com.skillbox.cryptobot.repository.SubscriberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class SubscriberCRUDService implements CRUDService<SubscriberDto> {

    private final SubscriberRepository subscriberRepository;

    @Override
    public Optional<SubscriberDto> getByChatId(Long chatId) {
        log.info("Получение подписчика по chatId = " + chatId);
        return subscriberRepository.findSubscriberByChatId(chatId)
                .stream()
                .map(SubscriberCRUDService::mapToDto)
                .findFirst();
    }

    @Override
    public Optional<Double> getPriceByChatId(Long chatId) {
        log.info("Получение цены подписки по chatId = " + chatId);
        return subscriberRepository.findSubscriberByChatId(chatId)
                .stream()
                .findFirst()
                .map(Subscriber::getPrice);
    }

    @Override
    public List<SubscriberDto> getSubscribersByPriceGreaterThan(double currentPrice) {
        log.info("Поиск подписчиков с ценой подписки больше текущего курса");
        return subscriberRepository.findSubscribersByPriceGreaterThan(currentPrice)
                .stream()
                .map(SubscriberCRUDService::mapToDto)
                .toList();
    }


    @Override
    public void create(SubscriberDto subscriberDto) {
        subscriberRepository.save(mapToEntity(subscriberDto));
        log.info("Новый подписчик создан!");
    }

    @Override
    public boolean isExistsByChatId(Long chatId) {
        log.info("Проверка существования подписчика по chatId");
        return subscriberRepository.existsByChatId(chatId);
    }

    @Override
    public void update(SubscriberDto subscriberDto) {
        subscriberRepository.save(mapToEntity(subscriberDto));
        log.info("Информация о подписчике обновлена!");
    }

    public static Subscriber mapToEntity(SubscriberDto subscriberDto) {
        Subscriber subscriber = new Subscriber();
        subscriber.setUuid(subscriberDto.getUuid());
        subscriber.setChatId(subscriberDto.getChatId());
        subscriber.setPrice(subscriberDto.getPrice());
        return subscriber;
    }

    public static SubscriberDto mapToDto(Subscriber subscriber) {
        SubscriberDto subscriberDto = new SubscriberDto();
        subscriberDto.setUuid(subscriber.getUuid());
        subscriberDto.setChatId(subscriber.getChatId());
        subscriberDto.setPrice(subscriber.getPrice());
        return subscriberDto;
    }

}
