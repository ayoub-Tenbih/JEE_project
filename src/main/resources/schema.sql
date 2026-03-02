-- EduForum SQLite Schema
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    role VARCHAR(20) DEFAULT 'STUDENT' CHECK(role IN ('STUDENT','ADMIN')),
    is_active INTEGER DEFAULT 1,
    avatar_url VARCHAR(255),
    bio TEXT,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS modules (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name VARCHAR(100) NOT NULL,
    description TEXT,
    icon VARCHAR(50),
    color VARCHAR(20),
    created_by INTEGER REFERENCES users(id),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS topics (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    title VARCHAR(255) NOT NULL,
    content TEXT NOT NULL,
    module_id INTEGER REFERENCES modules(id) ON DELETE CASCADE,
    author_id INTEGER REFERENCES users(id),
    is_solved INTEGER DEFAULT 0,
    views INTEGER DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS messages (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    content TEXT NOT NULL,
    topic_id INTEGER REFERENCES topics(id) ON DELETE CASCADE,
    author_id INTEGER REFERENCES users(id),
    is_accepted INTEGER DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS notifications (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER REFERENCES users(id),
    message TEXT NOT NULL,
    link VARCHAR(255),
    is_read INTEGER DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Seed data (admin password hash updated on startup by DbInitListener)
INSERT OR IGNORE INTO users (id, username, email, password_hash, role, is_active, bio, created_at)
VALUES(1,'admin','admin@forum.com','$2a$10$placeholder_will_be_replaced_by_listener','ADMIN',1,'Platform administrator',CURRENT_TIMESTAMP);

INSERT OR IGNORE INTO modules(id,name,description,icon,color,created_by,created_at) VALUES
(1,'Jakarta EE','Enterprise Java development','☕','#4f46e5',1,CURRENT_TIMESTAMP),
(2,'Java Core','Core Java concepts','🔷','#0891b2',1,CURRENT_TIMESTAMP),
(3,'Spring Framework','Spring ecosystem','🌱','#16a34a',1,CURRENT_TIMESTAMP),
(4,'Algorithms','Data structures & algorithms','🧮','#dc2626',1,CURRENT_TIMESTAMP),
(5,'Databases','SQL, NoSQL, ORM','🗄️','#d97706',1,CURRENT_TIMESTAMP);
