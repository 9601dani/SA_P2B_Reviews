CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE SCHEMA reviews;

CREATE TYPE reviews.review_target_type AS ENUM ('MOVIE', 'ROOM', 'SNACK');

CREATE TABLE reviews.reviews (
    id UUID PRIMARY KEY DEFAULT uuid_generate_v4(),
    user_id UUID NOT NULL,  -- References User Service user_id
    target_type reviews.review_target_type NOT NULL,
    target_id UUID NOT NULL,  -- movie_id, room_id, or snack_id
    title VARCHAR(50) NOT NULL,
    comment TEXT NOT NULL,
    rating INTEGER CHECK (rating >= 1 AND rating <= 5),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);

