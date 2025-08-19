CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(30) NOT NULL
);

CREATE TABLE courses (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE topics (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  message TEXT NOT NULL,
  created_at DATETIME NOT NULL,
  status VARCHAR(30) NOT NULL,
  author_id BIGINT NOT NULL,
  course_id BIGINT NOT NULL,
  CONSTRAINT fk_topics_author FOREIGN KEY (author_id) REFERENCES users(id),
  CONSTRAINT fk_topics_course FOREIGN KEY (course_id) REFERENCES courses(id),
  CONSTRAINT uq_topics_title_message UNIQUE (title, message)
);
