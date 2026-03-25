-- Sprint 3-Bis: Table DEMANDE_STATUT

-- Table DEMANDE_STATUT pour suivre le statut de chaque demande
CREATE TABLE IF NOT EXISTS demande_statut (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_demande BIGINT NOT NULL,
    i_statut VARCHAR(50) NOT NULL,
    date_statut DATE NOT NULL,
    FOREIGN KEY (id_demande) REFERENCES demande(id)
);

-- Insertion d'un exemple de statut
-- INSERT INTO demande_statut (id_demande, i_statut, date_statut) VALUES (1, 'En attente', '2024-01-01');