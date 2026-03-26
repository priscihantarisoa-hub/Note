-- Sprint 4: Devis d'étude
-- Table TypeDevis
CREATE TABLE IF NOT EXISTS type_devis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(100)
);

-- Table Devis
CREATE TABLE IF NOT EXISTS devis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    montant_total DOUBLE,
    date DATE,
    demande_id BIGINT,
    type_devis_id BIGINT,
    nom_client VARCHAR(255),
    adresse VARCHAR(500),
    telephone VARCHAR(50),
    FOREIGN KEY (demande_id) REFERENCES demande(id),
    FOREIGN KEY (type_devis_id) REFERENCES type_devis(id)
);

-- Table DetailsDevis
CREATE TABLE IF NOT EXISTS details_devis (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(255),
    prix_unitaire DOUBLE,
    quantite INT,
    montant DOUBLE,
    devis_id BIGINT,
    FOREIGN KEY (devis_id) REFERENCES devis(id) ON DELETE CASCADE
);

-- Insert default TypeDevis
INSERT INTO type_devis (libelle) VALUES ('Étude');
INSERT INTO type_devis (libelle) VALUES ('Forage');