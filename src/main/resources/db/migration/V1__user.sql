CREATE TABLE "user"
(
    id         BIGSERIAL PRIMARY KEY,
    email      VARCHAR(320) NOT NULL UNIQUE,
    password   TEXT         NOT NULL,
    created_at TIMESTAMPTZ  NOT NULL DEFAULT now()
);