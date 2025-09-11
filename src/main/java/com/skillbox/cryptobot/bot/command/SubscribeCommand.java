package com.skillbox.cryptobot.bot.command;

import com.skillbox.cryptobot.utils.TextUtil;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.extensions.bots.commandbot.commands.IBotCommand;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.bots.AbsSender;

import java.util.regex.Pattern;

/**
 * Обработка команды подписки на курс валюты
 */
@Service
@AllArgsConstructor
@Slf4j
public class SubscribeCommand implements IBotCommand {
    private CommandUtil commandUtil;
    private static final String NOT_VALID_INPUT_TEXT = """
            Вводимая команда должна соответствовать шаблону:
            /subscribe [число]
            где [число] может быть целым или с дробной частью с количеством разрядов после запятой от 1 до 3
            Например:
            /subscribe 120000
            или
            /subscribe 120000,123""";

    @Override
    public String getCommandIdentifier() {
        return "subscribe";
    }

    @Override
    public String getDescription() {
        return "Подписывает пользователя на стоимость биткоина";
    }

    @Override
    public void processMessage(AbsSender absSender, Message message, String[] arguments) {
        if (arguments.length == 0) {
            commandUtil.sendMessage(absSender, message, getCommandIdentifier(), NOT_VALID_INPUT_TEXT);
            return;
        }
        String inputPrice = arguments[0].replaceAll(",", ".");
        if (isValidPrice(inputPrice)) {
            double newPrice = Double.parseDouble(inputPrice);
            commandUtil.updateSubscriber(message.getChatId(), newPrice);
            commandUtil.showBitcoinPrice(absSender, message, getCommandIdentifier());
            String textForUser = "Новая подписка создана на стоимость " + TextUtil.toString(newPrice) + " USD";
            commandUtil.sendMessage(absSender, message, getCommandIdentifier(), textForUser);
        } else {
            commandUtil.sendMessage(absSender, message, getCommandIdentifier(), NOT_VALID_INPUT_TEXT);
        }
    }

    private boolean isValidPrice(String price) {
        String regex = "\\d+([,.]\\d{1,3})?";
        Pattern pricePattern = Pattern.compile(regex);
        return pricePattern.matcher(price).matches();
    }

}