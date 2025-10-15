-- Create roles table
CREATE TABLE If NOT EXISTS roles (
  id BIGSERIAL PRIMARY KEY,
  name VARCHAR(50) NOT NULL UNIQUE,
  description TEXT
);

-- Create users table
CREATE TABLE If NOT EXISTS users (
  id BIGSERIAL PRIMARY KEY,
  username VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  email VARCHAR(100) UNIQUE,
  active BOOLEAN DEFAULT TRUE
);

-- Create user_roles join table
CREATE TABLE IF NOT EXISTS user_roles (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY (user_id, role_id),
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

-- Optional: Seed initial roles
INSERT INTO roles (name, description) VALUES
  ('ROLE_ADMIN', 'Administrator access'),
  ('ROLE_USER', 'Standard user access'),
  ('ROLE_MANAGER', 'Transaction manager access')
  on conflict(name) do nothing;
  
  -- Insert admin user (password should be BCrypt-encoded)
INSERT INTO users (username, password, email, active)
VALUES ('admin', '$2a$10$7QJzQ9vY1xK9ZzK8YzQ9UOeJZzK8YzQ9UOeJZzK8YzQ9UOeJZzK8Yz', 'admin@example.com', TRUE);


-- Get the generated user ID (assuming it's 1 for simplicity)
-- Get the role ID for ROLE_ADMIN
-- You can also use subqueries if needed

-- Assign ROLE_ADMIN to admin user
INSERT INTO user_roles (user_id, role_id)
VALUES (
  (SELECT id FROM users WHERE username = 'admin'),
  (SELECT id FROM roles WHERE name = 'ROLE_ADMIN')
);

