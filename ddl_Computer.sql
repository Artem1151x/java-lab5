CREATE TABLE computer
(
    id              INT AUTO_INCREMENT NOT NULL,
    computer_model  VARCHAR(255)       NULL,
    cpu_id          INT                NULL,
    gpu_model       VARCHAR(255)       NULL,
    memory_capacity INT                NULL,
    psu_rating      INT                NULL,
    price           INT                NULL,
    CONSTRAINT pk_computer PRIMARY KEY (id)
);

ALTER TABLE computer
    ADD CONSTRAINT FK_COMPUTER_ON_CPU FOREIGN KEY (cpu_id) REFERENCES cpu (id);