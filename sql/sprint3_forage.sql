-- Sprint 3: Tables pour le projet forage

-- Table CLIENT
CREATE TABLE IF NOT EXISTS client (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(255) NOT NULL,
    contact VARCHAR(255) NOT NULL
);

-- Table DEMANDE
CREATE TABLE IF NOT EXISTS demande (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    date_demande DATE NOT NULL,
    client_id BIGINT NOT NULL,
    lieu VARCHAR(255) NOT NULL,
    devis VARCHAR(255),
    FOREIGN KEY (client_id) REFERENCES client(id)
);

-- Table DEVIS (pour référence future)
CREATE TABLE IF NOT EXISTS devis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    demande_id BIGINT NOT NULL,
    montant DECIMAL(10,2),
    statut VARCHAR(50),
    FOREIGN KEY (demande_id) REFERENCES demande(id)
);