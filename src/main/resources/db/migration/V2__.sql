ALTER TABLE product
    ADD quantity INT NULL;

ALTER TABLE product
    ADD rating INT NULL;

ALTER TABLE product
    MODIFY quantity INT NOT NULL;

ALTER TABLE product
    MODIFY rating INT NOT NULL;

DROP TABLE category_seq;

DROP TABLE jt_users_seq;

DROP TABLE mentor_seq;

DROP TABLE product_seq;

DROP TABLE st_users_seq;

DROP TABLE student_seq;

DROP TABLE tpc_users_seq;

ALTER TABLE st_users
    MODIFY psp INT NOT NULL;

ALTER TABLE st_users
    MODIFY rating INT NOT NULL;