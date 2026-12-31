INSERT INTO zone (nom) VALUES ('Sousse'), ('Monastir'), ('Tunis');

INSERT INTO livreur (nom, prenom, telephone) VALUES
                                                 ('Ben Salah', 'Karim', '20111222'),
                                                 ('Trabelsi', 'Sami', '50333444');

INSERT INTO livreur_zones (livreur_id, zone_id) VALUES (1, 1), (1, 2), (2, 3);