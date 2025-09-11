package com.skillbox.cryptobot.bot.command;

import com.skillbox.cryptobot.dto.SubscriberDto;
import com.skillbox.cryptobot.services.SubscriberCRUDService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.extensions.bots.commandbot.commands.IBotCommand;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.bots.AbsSender;


/**
 * Обработка команды начала работы с ботом
 */
@Service
@AllArgsConstructor
@Slf4j
public class StartCommand implements IBotCommand {
    private final SubscriberCRUDService subscriberCRUDService;
    private CommandUtil commandUtil;

    @Override
    public String getCommandIdentifier() {
        return "start";
    }

    @Override
    public String getDescription() {
        return "Запускает бота";
    }

    private static final String START_TEXT = """
            Привет! Данный бот помогает отслеживать стоимость биткоина.
            Поддерживаемые команды:
             /get_price - получить стоимость биткоина
             /subscribe [число] - создать подписку на определённую стоимость биткоина
             /get_subscription - получить текущую подписку
             /unsubscribe - отменить подписку
            """;

    @Override
    public void processMessage(AbsSender absSender, Message message, String[] arguments) {
        Long chatId = message.getChatId();
        if (!isExistsSubscriber(chatId)) {
            createNewSubscriber(chatId);
        }
        commandUtil.sendMessage(absSender, message, getCommandIdentifier(), START_TEXT);
    }

    private boolean isExistsSubscriber(Long chatId) {
        return subscriberCRUDService.isExistsByChatId(chatId);
    }

    private void createNewSubscriber(Long chatId) {
        SubscriberDto subscriberDto = new SubscriberDto();
        subscriberDto.setChatId(chatId);
        subscriberDto.setPrice(null);
        subscriberCRUDService.create(subscriberDto);
    }
}