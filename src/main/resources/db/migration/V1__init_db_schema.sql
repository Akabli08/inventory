
CREATE TABLE IF NOT EXISTS basic_user (
    id varchar(255) NOT NULL,
    tracer INTEGER,
    created_date TIMESTAMP,
    updated_date TIMESTAMP,
    username VARCHAR(255) NOT NULl,
    password VARCHAR(255) NOT NULL,
    CONSTRAINT pk_basic_user_id PRIMARY KEY (id),
    INDEX idx_basic_user_username (username)
);

CREATE TABLE IF NOT EXISTS role (
      id varchar(255) NOT NULL,
      tracer INTEGER,
      created_date TIMESTAMP,
      updated_date TIMESTAMP,
      name VARCHAR(255) NOT NULL,
      description VARCHAR(255),
      CONSTRAINT pk_role_id PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS basic_user_role (
    user_id VARCHAR(255) NOT NULL,
    role_id VARCHAR(255) NOT NULL,
    CONSTRAINT pk_basic_user_role PRIMARY KEY (user_id, role_id),
    CONSTRAINT fk_basic_user_role_user FOREIGN KEY (user_id) REFERENCES basic_user(id),
    CONSTRAINT fk_basic_user_role_role FOREIGN KEY (role_id) REFERENCES role(id)
);

CREATE TABLE IF NOT EXISTS flight (
    id                      VARCHAR(255) NOT NULL,
    tracer                  INTEGER,
    created_date            TIMESTAMP,
    updated_date            TIMESTAMP,
    flight_number           VARCHAR(255),
    flight_iata_code        VARCHAR(255),
    starting_date           TIMESTAMP,
    landing_date            TIMESTAMP,
    airport_origin_code     VARCHAR(255),
    airport_destination_code VARCHAR(255),
    CONSTRAINT pk_flight_id PRIMARY KEY (id),
    INDEX idx_flight_number (flight_number),
    INDEX idx_flight_iata_code (flight_iata_code),
    INDEX idx_airport_origin_code (airport_origin_code),
    INDEX idx_airport_destination_code (airport_destination_code)
);