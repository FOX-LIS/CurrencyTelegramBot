package com.skillbox.cryptobot.utils;

import com.google.common.math.DoubleMath;

public class TextUtil {

    public static String toString(double value) {
        if (DoubleMath.isMathematicalInteger(value)) {
            return String.format("%d", (long) value);
        }
        return String.format("%.3f", value);
    }
}
