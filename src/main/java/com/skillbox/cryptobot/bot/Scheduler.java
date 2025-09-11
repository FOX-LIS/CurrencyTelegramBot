package com.skillbox.cryptobot.bot;

import com.skillbox.cryptobot.services.CryptoCurrencyService;
import com.skillbox.cryptobot.services.SubscriberCRUDService;
import com.skillbox.cryptobot.utils.TextUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;

import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@RequiredArgsConstructor
public class Scheduler {
    private final CryptoCurrencyService cryptoCurrencyService;
    private final SubscriberCRUDService subscriberCRUDService;
    private final CryptoBot cryptoBot;
    @Value("${telegram.bot.request.delay.value}")
    private Integer requestDelayValue;
    @Value("${telegram.bot.request.delay.unit}")
    private String requestDelayUnit;
    private static final HashMap<Long, Long> delaysHashMap = new HashMap<>();

    @Scheduled(fixedRateString = "${telegram.bot.request.rate.value}", timeUnit = TimeUnit.MINUTES)
    @Async
    public void refreshRequest() throws IOException {
        TimeUnit delayTimeUnit = TimeUnit.valueOf(requestDelayUnit);
        long requestDelayInMillis = delayTimeUnit.toMillis(requestDelayValue);
        double currentBitcoinPrice = cryptoCurrencyService.getBitcoinPrice();
        subscriberCRUDService.getSubscribersByPriceGreaterThan(currentBitcoinPrice)
                .forEach(subscriberDto ->
                {
                    Long chatId = subscriberDto.getChatId();
                    if (delaysHashMap.containsKey(chatId)) {
                        long currentTime = System.currentTimeMillis(),
                                userTimer = delaysHashMap.get(chatId),
                                totalTimer = currentTime - userTimer;
                        if (totalTimer < requestDelayInMillis) {
                            return;
                        }
                    }
                    SendMessage answer = new SendMessage();
                    answer.setChatId(chatId);
                    answer.setText("Пора покупать, стоимость биткоина "
                            + TextUtil.toString(currentBitcoinPrice) + " USD");
                    try {
                        Thread.sleep(50);
                        cryptoBot.execute(answer);
                        delaysHashMap.put(chatId, System.currentTimeMillis());
                    } catch (Exception e) {
                        log.error("Ошибка возникла в классе Scheduler", e);
                    }
                });
    }

}
