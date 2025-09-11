package com.skillbox.cryptobot.bot.command;

import com.skillbox.cryptobot.services.SubscriberCRUDService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.extensions.bots.commandbot.commands.IBotCommand;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.bots.AbsSender;

/**
 * Обработка команды отмены подписки на курс валюты
 */
@Service
@AllArgsConstructor
@Slf4j
public class UnsubscribeCommand implements IBotCommand {
    private final SubscriberCRUDService subscriberCRUDService;
    private CommandUtil commandUtil;

    @Override
    public String getCommandIdentifier() {
        return "unsubscribe";
    }

    @Override
    public String getDescription() {
        return "Отменяет подписку пользователя";
    }

    @Override
    public void processMessage(AbsSender absSender, Message message, String[] arguments) {
        subscriberCRUDService.getPriceByChatId(message.getChatId())
                .ifPresentOrElse(
                        price -> {
                            commandUtil.updateSubscriber(message.getChatId(), null);
                            commandUtil.sendMessage(absSender, message, getCommandIdentifier(),
                                    "Подписка отменена");
                        },
                        () -> commandUtil.sendMessage(absSender, message, getCommandIdentifier(),
                                "Активные подписки отсутствуют")
                );
    }
}