CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE IF NOT EXISTS users (
                                     id UUID PRIMARY KEY,
                                     telegram_id BIGINT NOT NULL UNIQUE,
                                     username TEXT,
                                     created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    is_active BOOLEAN NOT NULL DEFAULT true
    );

CREATE TABLE IF NOT EXISTS profiles (
                                        id UUID PRIMARY KEY,
                                        user_id UUID NOT NULL REFERENCES users(id),
    name TEXT,
    age INT,
    city TEXT,
    bio TEXT,
    gender TEXT,
    looking_for TEXT,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
    );

CREATE INDEX IF NOT EXISTS idx_profiles_city ON profiles(city);
CREATE INDEX IF NOT EXISTS idx_profiles_age ON profiles(age);