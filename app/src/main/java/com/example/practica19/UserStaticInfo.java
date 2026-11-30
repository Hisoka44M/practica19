package com.example.practica19;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    /** ключ параметра позиция */
    public final static String POSITION = "position";

    /** список пользователей */
    public static List<User> users = new ArrayList<>();

    public UserStaticInfo() {
        if (users.size() == 0) {
            AddUsersInList();
        }
    }

    private void AddUsersInList() {
        users.add(new User("Ирина", "Я сплю", 18, 0));
        users.add(new User("Полина", "Я качаюсь", 18, 1));
        users.add(new User("Оля", "Я играю", 18, 2));
        users.add(new User("Яна", "Я смотрю фильм", 18, 0));
    }
}