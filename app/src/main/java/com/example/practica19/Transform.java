package com.example.practica19;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Vibrator;

import static com.example.practica19.UserStaticInfo.LOGIN;
import static com.example.practica19.UserStaticInfo.PASSWORD;

public class Transform {
    // это будет именем файла настроек
    public static final String APP_PREFERENCES = "mysettings";

    /**
     * Перевод строки в число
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

    /**
     * Метод проверяет пустая строка или нет
     */
    public static Boolean StringNoNull(String string) {
        if (string == null) {
            return false;
        } else {
            return string.length() != 0;
        }
    }

    /**
     * Метод вызывает вибрацию на 1 секунду
     */
    public static void Vibrate(Context context) {
        long mills = 1000L;
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator != null && vibrator.hasVibrator()) {
            vibrator.vibrate(mills);
        }
    }

    /**
     * Метод сохраняет пользователя в файле настроек
     */
    public static void SaveUser(SharedPreferences sp, String login, String password) {
        SharedPreferences.Editor e = sp.edit();
        e.putString(LOGIN, login);
        e.putString(PASSWORD, password);
        e.apply();
    }
}
