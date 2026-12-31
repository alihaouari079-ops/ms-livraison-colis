CREATE TABLE expediteur (
                            id        BIGINT AUTO_INCREMENT PRIMARY KEY,
                            nom       VARCHAR(100) NOT NULL,
                            email     VARCHAR(150) NOT NULL UNIQUE,
                            telephone VARCHAR(20)  NOT NULL,
                            adresse   VARCHAR(255) NOT NULL
);

INSERT INTO expediteur (nom, email, telephone, adresse) VALUES
                                                            ('Boutique Yasmine', 'yasmine@example.com', '73111222', 'Sousse'),
                                                            ('Tech Store', 'techstore@example.com', '71333444', 'Tunis');