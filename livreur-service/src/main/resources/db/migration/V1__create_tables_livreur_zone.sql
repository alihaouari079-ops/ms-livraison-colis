-- Une zone de livraison (ville)
CREATE TABLE zone (
                      id  BIGINT AUTO_INCREMENT PRIMARY KEY,
                      nom VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE livreur (
                         id         BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nom        VARCHAR(100) NOT NULL,
                         prenom     VARCHAR(100) NOT NULL,
                         telephone  VARCHAR(20)  NOT NULL UNIQUE,
                         disponible BIT(1)       NOT NULL DEFAULT b'1'
);

-- Un livreur couvre plusieurs zones, une zone a plusieurs livreurs
CREATE TABLE livreur_zones (
                               livreur_id BIGINT NOT NULL,
                               zone_id    BIGINT NOT NULL,
                               PRIMARY KEY (livreur_id, zone_id),
                               FOREIGN KEY (livreur_id) REFERENCES livreur (id),
                               FOREIGN KEY (zone_id) REFERENCES zone (id)
);