package com.skillbox.cryptobot.bot.command;

import com.skillbox.cryptobot.services.SubscriberCRUDService;
import com.skillbox.cryptobot.utils.TextUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.extensions.bots.commandbot.commands.IBotCommand;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.bots.AbsSender;

@Service
@AllArgsConstructor
@Slf4j
public class GetSubscriptionCommand implements IBotCommand {
    private final SubscriberCRUDService subscriberCRUDService;
    private CommandUtil commandUtil;

    @Override
    public String getCommandIdentifier() {
        return "get_subscription";
    }

    @Override
    public String getDescription() {
        return "Возвращает текущую подписку";
    }

    @Override
    public void processMessage(AbsSender absSender, Message message, String[] arguments) {
        subscriberCRUDService.getPriceByChatId(message.getChatId())
                .ifPresentOrElse(price -> commandUtil.sendMessage(absSender, message, getCommandIdentifier(),
                                "Вы подписаны на стоимость биткоина " + TextUtil.toString(price) + " USD"),
                        () -> commandUtil.sendMessage(absSender, message, getCommandIdentifier(),
                                "Активные подписки отсутствуют"));
    }
}