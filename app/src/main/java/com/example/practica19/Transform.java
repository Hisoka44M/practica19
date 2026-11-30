package com.example.practica19;

public class Transform {
    /**
     * Перевод строки в число
     * @param whatParse Строка
     * @param defaultValue дефолтное значение (в случае неудачи)
     * @return число
     */
    public static int parseIntOrDefault(String whatParse, int defaultValue) {
        int parse;
        try {
            parse = Integer.parseInt(whatParse);
        } catch (Exception e) {
            parse = defaultValue;
        }
        return parse;
    }
}
