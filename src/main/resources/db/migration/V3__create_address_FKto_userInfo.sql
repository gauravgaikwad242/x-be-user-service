CREATE EXTENSION IF NOT EXISTS pgcrypto;

CREATE TABLE user_address (
     id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    address_line VARCHAR(300),
    city VARCHAR(50),
    country_state VARCHAR(50),
    country VARCHAR(50),
    user_info UUID,

    -- constraint is just name of the relation, if not provided db with auto generate it
    CONSTRAINT fk_user_address_user
        FOREIGN KEY (user_info)
        REFERENCES user_info(id)
        ON DELETE CASCADE
);

