CREATE TABLE category
(
    id   BIGINT NOT NULL,
    name VARCHAR(255) NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE category_seq
(
    next_val BIGINT NULL
);

CREATE TABLE jt_mentors
(
    rating INT    NOT NULL,
    id     BIGINT NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE jt_students
(
    batch VARCHAR(255) NULL,
    psp   INT    NOT NULL,
    id    BIGINT NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE jt_users
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE jt_users_seq
(
    next_val BIGINT NULL
);

CREATE TABLE mentor
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    rating   INT    NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE mentor_seq
(
    next_val BIGINT NULL
);

CREATE TABLE product
(
    id            BIGINT NOT NULL,
    `description` VARCHAR(255) NULL,
    price         BIGINT NULL,
    title         VARCHAR(255) NULL,
    category_id   BIGINT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE product_seq
(
    next_val BIGINT NULL
);

CREATE TABLE st_users
(
    user_type INT    NOT NULL,
    id        BIGINT NOT NULL,
    email     VARCHAR(255) NULL,
    name      VARCHAR(255) NULL,
    password  VARCHAR(255) NULL,
    rating    INT NULL,
    batch     VARCHAR(255) NULL,
    psp       INT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE st_users_seq
(
    next_val BIGINT NULL
);

CREATE TABLE student
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    batch    VARCHAR(255) NULL,
    psp      INT    NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE student_seq
(
    next_val BIGINT NULL
);

CREATE TABLE tpc_mentors
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    rating   INT    NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE tpc_students
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    batch    VARCHAR(255) NULL,
    psp      INT    NOT NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE tpc_users
(
    id       BIGINT NOT NULL,
    email    VARCHAR(255) NULL,
    name     VARCHAR(255) NULL,
    password VARCHAR(255) NULL,
    CONSTRAINT `PRIMARY` PRIMARY KEY (id)
);

CREATE TABLE tpc_users_seq
(
    next_val BIGINT NULL
);

ALTER TABLE product
    ADD CONSTRAINT FK1mtsbur82frn64de7balymq9s FOREIGN KEY (category_id) REFERENCES category (id) ON DELETE NO ACTION;

CREATE INDEX FK1mtsbur82frn64de7balymq9s ON product (category_id);

ALTER TABLE jt_students
    ADD CONSTRAINT FK534wfa4nabcl3uw6chpauh8d9 FOREIGN KEY (id) REFERENCES jt_users (id) ON DELETE NO ACTION;

ALTER TABLE jt_mentors
    ADD CONSTRAINT FKp3057b7l9glhek7cfjkre3exr FOREIGN KEY (id) REFERENCES jt_users (id) ON DELETE NO ACTION;