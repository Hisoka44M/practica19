package com.example.practica19;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    public final static String POSITION = "position";
    public final static String LOGIN = "login";
    public final static String USERS_SIGN_IN_INFO = "UsersSignInInfo";
    public final static String USERS_PROFILE_INFO = "UsersProfileInfo";
    /** "ключ" пароля */
    public final static String PASSWORD = "password";
    public final static String PROFILE_ID = "profileId";
    public final static String NAME = "name";
    public final static String AGE = "age";
    public final static String STATE = "state";

    /** id пользователя */
    public static String profileId;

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