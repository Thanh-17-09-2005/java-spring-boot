package com.javaweb.utils;

public class NumberUtil {
    public static boolean isNumber(String value) {
        try {
            Long.parseLong(value);
            return true;
        } catch(NumberFormatException ex) {
            return false;
        }
    }
}
