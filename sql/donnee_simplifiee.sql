-- Données simplifiées pour tester la nouvelle logique "plus proche"
SET FOREIGN_KEY_CHECKS = 0; 
TRUNCATE TABLE note; 
TRUNCATE TABLE parametre; 
TRUNCATE TABLE resolution; 
TRUNCATE TABLE operateur; 
TRUNCATE TABLE matiere; 
TRUNCATE TABLE correcteur; 
TRUNCATE TABLE candidat; SET FOREIGN_KEY_CHECKS = 1;


INSERT INTO candidat (nom) VALUES 
('Candidat1'),
('Candidat2');


INSERT INTO correcteur (nom) VALUES 
('Correcteur1'),
('Correcteur2'),
('Correcteur3');


INSERT INTO matiere (nom) VALUES 
('JAVA'),
('PHP');


INSERT INTO operateur (operateur) VALUES 
('<'),
('<='),
('>'),
('>=');


INSERT INTO resolution (resolution) VALUES 
('plus petit'),
('plus grand'),
('moyenne');


INSERT INTO note (correcteur_id, candidat_id, matiere_id, note) VALUES 
(1, 1, 1, 15),
(2, 1, 1, 10),
(3, 1, 1, 12),

(1, 2, 1, 9),
(2, 2, 1, 8),
(3, 2, 1, 11),

(1, 1, 2, 10),
(2, 1, 2, 10),

(1, 2, 2, 13),
(2, 2, 2, 11);


INSERT INTO parametre (matiere_id, operateur_id, seuil_sum_diff, resolution_id) VALUES 
(1, 4, 7, 2),  -- >= 7  plus grand
(1, 4, 5, 1),  -- >= 5  plus petit

(2, 2, 2, 1),  -- <= 2  plus petit
(2, 3, 2, 2);  -- > 2   plus grand