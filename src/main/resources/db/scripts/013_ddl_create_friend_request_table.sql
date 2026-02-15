CREATE TABLE friend_request
(
    id SERIAL PRIMARY KEY,
    created TIMESTAMP,
    app_user_from_id INT REFERENCES app_user (id),
    app_user_to_id INT REFERENCES  app_user (id),
    accepted BOOLEAN
);