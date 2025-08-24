INSERT INTO users (id, name, email, password_hash, created, modified, last_login, token, active) VALUES
  ('11111111-1111-1111-1111-111111111111',
   'Juan Rodriguez',
   'juan@rodriguez.org',
   CURRENT_TIMESTAMP,
   CURRENT_TIMESTAMP,
   CURRENT_TIMESTAMP,
   'JWT_SAMPLE_TOKEN_1',
   TRUE),

  ('22222222-2222-2222-2222-222222222222',
   'Ana María',
   'ana@example.com',
   CURRENT_TIMESTAMP,
   CURRENT_TIMESTAMP,
   CURRENT_TIMESTAMP,
   'JWT_SAMPLE_TOKEN_2',
   TRUE);

INSERT INTO phones (number, citycode, contrycode, user_id) VALUES
  ('1234567', '1', '57', '11111111-1111-1111-1111-111111111111'),
  ('7654321', '1', '57', '11111111-1111-1111-1111-111111111111'),
  ('5551234', '2', '34', '22222222-2222-2222-2222-222222222222');
