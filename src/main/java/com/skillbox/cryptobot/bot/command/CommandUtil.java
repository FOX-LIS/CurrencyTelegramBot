package com.skillbox.cryptobot.bot.command;

import com.skillbox.cryptobot.services.CryptoCurrencyService;
import com.skillbox.cryptobot.services.SubscriberCRUDService;
import com.skillbox.cryptobot.utils.TextUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.bots.AbsSender;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.IOException;


@Service
@AllArgsConstructor
@Slf4j
public class CommandUtil {

    private final CryptoCurrencyService cryptoCurrencyService;

    private final SubscriberCRUDService subscriberCRUDService;

    public void sendMessage(AbsSender absSender, Message message,
                            String CommandIdentifier, String textForUser) {
        SendMessage answer = new SendMessage();
        Long chatId = message.getChatId();
        answer.setChatId(chatId);
        answer.setText(textForUser);
        try {
            absSender.execute(answer);
        } catch (TelegramApiException e) {
            log.error("Ошибка возникла в " + CommandIdentifier + " методе", e);
        }
    }

    public void showBitcoinPrice(AbsSender absSender, Message message, String CommandIdentifier) {
        try {
            double bitcoinPrice = cryptoCurrencyService.getBitcoinPrice();
            String textForUser = "Текущая цена биткоина " + TextUtil.toString(bitcoinPrice) + " USD";
            sendMessage(absSender, message, "showBitcoinPrice", textForUser);
        } catch (IOException e) {
            log.error("Ошибка возникла при получении текущей стоимости биткоина в методе " + CommandIdentifier, e);
        }
    }

    public void updateSubscriber(Long chatId, Double newPrice) {
        subscriberCRUDService.getByChatId(chatId).ifPresent(subscriberDto ->
                {
                    subscriberDto.setPrice(newPrice);
                    subscriberCRUDService.update(subscriberDto);
                }
        );
    }
}
