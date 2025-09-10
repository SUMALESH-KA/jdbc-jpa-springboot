-- Stories table
CREATE TABLE IF NOT EXISTS stories
(
    id         uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
    title      varchar(20) NOT NULL,
    body       varchar(255) NOT NULL,
    status     varchar(10) NOT NULL DEFAULT 'DRAFT',
    uploaded_by uuid NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (uploaded_by) REFERENCES users(id) ON DELETE CASCADE
);

-- Comments table
CREATE TABLE IF NOT EXISTS comments
(
    id         uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
    story_id   uuid NOT NULL,
    comment    TEXT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    commented_by uuid NOT NULL,
    FOREIGN KEY (commented_by) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (story_id) REFERENCES stories(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS users(
    id uuid PRIMARY KEY DEFAULT uuid_generate_v4(),
    name varchar(20) NOT NULL,
    email varchar(255) NOT NULL,
    password varchar(255) NOT NULL,
    role varchar(20) NOT NULL DEFAULT 'USER',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
