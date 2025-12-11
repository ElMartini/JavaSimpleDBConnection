CREATE TABLE IF NOT EXISTS Authors(
    id INT NOT NULL,
    first_name varchar(100) NOT NULL,
    last_name varchar(100) NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE IF NOT EXISTS Books(
    id INT NOT NULL,
    author_id INT NOT NULL,
    title varchar(250) NOT NULL,
    abstract text NOT NULL,
    PRIMARY KEY(id)
);

CREATE TABLE IF NOT EXISTS spring_session (
  primary_id       CHAR(36) NOT NULL,
  session_id       CHAR(36) NOT NULL,
  creation_time    BIGINT NOT NULL,
  last_access_time BIGINT NOT NULL,
  max_inactive_interval INT NOT NULL,
  expiry_time      BIGINT NOT NULL,
  principal_name   VARCHAR(100),
  CONSTRAINT spring_session_pkey PRIMARY KEY (primary_id)
);

CREATE TABLE IF NOT EXISTS spring_session_attributes (
  session_primary_id CHAR(36) NOT NULL,
  attribute_name     VARCHAR(200) NOT NULL,
  attribute_bytes    BYTEA NOT NULL,
  CONSTRAINT spring_session_attributes_pkey PRIMARY KEY (session_primary_id, attribute_name),
  CONSTRAINT spring_session_attributes_fk FOREIGN KEY (session_primary_id) REFERENCES spring_session (primary_id) ON DELETE CASCADE
);