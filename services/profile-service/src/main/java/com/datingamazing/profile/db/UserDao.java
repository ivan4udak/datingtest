package com.datingamazing.profile.db;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Repository
public class UserDao {
    private final JdbcTemplate jdbc;

    public UserDao(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<UUID> findIdByTelegramId(long telegramId) {
        return jdbc.query(
                "SELECT id FROM users WHERE telegram_id = ?",
                rs -> rs.next() ? Optional.of((UUID) rs.getObject("id")) : Optional.empty(),
                telegramId
        );
    }

    public UUID insertUser(long telegramId, String username) {
        UUID id = UUID.randomUUID();
        jdbc.update(
                "INSERT INTO users(id, telegram_id, username, created_at, is_active) VALUES (?, ?, ?, ?, true)",
                id, telegramId, username, Timestamp.from(Instant.now())
        );
        return id;
    }

    public UUID createUserIfNotExists(long telegramId, String username) {
        return findIdByTelegramId(telegramId).orElseGet(() -> insertUser(telegramId, username));
    }
}