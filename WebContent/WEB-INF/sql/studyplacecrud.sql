CREATE DATABASE IF NOT EXISTS studyplacecrud CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE studyplacecrud;

CREATE TABLE IF NOT EXISTS salle (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nom VARCHAR(100) NOT NULL,
  capacite INT NOT NULL,
  etage INT NOT NULL,
  est_active BOOLEAN DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS place (
  id INT AUTO_INCREMENT PRIMARY KEY,
  numero VARCHAR(20) NOT NULL,
  salle_id INT NOT NULL,
  statut ENUM('LIBRE','OCCUPEE','HORS_SERVICE') DEFAULT 'LIBRE',
  equipements VARCHAR(255),
  CONSTRAINT fk_place_salle_simple FOREIGN KEY (salle_id) REFERENCES salle(id) ON DELETE CASCADE,
  CONSTRAINT uk_place_numero_salle UNIQUE (numero, salle_id)
);

CREATE TABLE IF NOT EXISTS reservation (
  id INT AUTO_INCREMENT PRIMARY KEY,
  etudiant_id INT NOT NULL,
  place_id INT NOT NULL,
  date_debut DATETIME NOT NULL,
  date_fin DATETIME NOT NULL,
  statut ENUM('ACTIVE','TERMINEE','ANNULEE','EN_ATTENTE') DEFAULT 'ACTIVE',
  CONSTRAINT fk_reservation_place_simple FOREIGN KEY (place_id) REFERENCES place(id) ON DELETE CASCADE
);

INSERT INTO salle(nom, capacite, etage, est_active)
SELECT 'Salle A', 30, 1, TRUE
WHERE NOT EXISTS (SELECT 1 FROM salle WHERE nom = 'Salle A');

INSERT INTO salle(nom, capacite, etage, est_active)
SELECT 'Salle B', 24, 2, TRUE
WHERE NOT EXISTS (SELECT 1 FROM salle WHERE nom = 'Salle B');

INSERT INTO place(numero, salle_id, statut, equipements)
SELECT 'A1', id, 'LIBRE', 'prise,wifi'
FROM salle
WHERE nom = 'Salle A'
  AND NOT EXISTS (SELECT 1 FROM place WHERE numero = 'A1');

INSERT INTO place(numero, salle_id, statut, equipements)
SELECT 'A2', id, 'LIBRE', 'fenetre,prise'
FROM salle
WHERE nom = 'Salle A'
  AND NOT EXISTS (SELECT 1 FROM place WHERE numero = 'A2');
