CREATE TABLE colis (
                       id            BIGINT AUTO_INCREMENT PRIMARY KEY,
                       code_suivi    VARCHAR(20) UNIQUE,
                       description   VARCHAR(255) NOT NULL,
                       poids         DOUBLE       NOT NULL,
                       adresse       VARCHAR(255) NOT NULL,
                       zone          VARCHAR(100) NOT NULL,
                       statut        VARCHAR(20)  NOT NULL,
                       date_creation DATETIME(6)  NOT NULL,
    -- Simples numeros : l'expediteur et le livreur sont dans d'autres bases
                       expediteur_id BIGINT       NOT NULL,
                       livreur_id    BIGINT       NOT NULL
);