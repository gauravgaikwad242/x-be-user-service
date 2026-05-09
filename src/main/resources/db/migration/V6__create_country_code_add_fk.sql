-- =========================================
-- Create sequence for country_code table
-- =========================================

CREATE SEQUENCE IF NOT EXISTS country_id_seq
START WITH 100
INCREMENT BY 1;


-- =========================================
-- Create country_code table
-- =========================================

CREATE TABLE IF NOT EXISTS country_code (
    id INTEGER PRIMARY KEY DEFAULT nextval('country_id_seq'),

    country_code VARCHAR(10) NOT NULL,

    country_name VARCHAR(100) NOT NULL
);


-- =========================================
-- Add country_code_id column to user_address
-- =========================================

ALTER TABLE user_address
ADD COLUMN IF NOT EXISTS country_code_id INTEGER;


-- =========================================
-- Add foreign key constraint
-- =========================================

ALTER TABLE user_address
ADD CONSTRAINT fk_user_address_country_code
FOREIGN KEY (country_code_id)
REFERENCES country_code(id);