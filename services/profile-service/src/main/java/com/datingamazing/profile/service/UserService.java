package com.datingamazing.profile.service;

import com.datingamazing.profile.db.UserDao;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserDao userDao;

    public UserService(UserDao userDao) {
        this.userDao = userDao;
    }

    public UUID createOrGet(long telegramId, String username) {
        return userDao.createUserIfNotExists(telegramId, username);
    }
}