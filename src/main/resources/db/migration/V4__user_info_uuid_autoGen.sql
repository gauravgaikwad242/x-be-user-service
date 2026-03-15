ALTER TABLE user_info
ALTER COLUMN id
SET DEFAULT gen_random_uuid();