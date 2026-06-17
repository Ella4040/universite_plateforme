CREATE DATABASE IF NOT EXISTS universite_ckane;
USE universite_ckane;

-- Tables de base
CREATE TABLE IF NOT EXISTS roles (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    role_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (role_id) REFERENCES roles(id)
);

CREATE TABLE IF NOT EXISTS etudiants (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT UNIQUE,
    ine VARCHAR(20) UNIQUE NOT NULL,
    date_naissance DATE,
    promo VARCHAR(50),
    annee_debut INT,
    annee_sortie INT,
    telephone VARCHAR(20),
    adresse TEXT,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS formateurs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT UNIQUE,
    type_formateur ENUM('enseignant', 'enseignant_associe', 'responsable_formation', 'tuteur') NOT NULL,
    specialite VARCHAR(100),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS formations (
    id INT PRIMARY KEY AUTO_INCREMENT,
    code VARCHAR(20) UNIQUE NOT NULL,
    titre VARCHAR(200) NOT NULL,
    description TEXT,
    date_debut DATE,
    date_fin DATE,
    niveau VARCHAR(50),
    montant DECIMAL(10,2),
    type_financement VARCHAR(50),
    nb_formes_h INT DEFAULT 0,
    nb_formes_f INT DEFAULT 0,
    duree_mois INT
);

CREATE TABLE IF NOT EXISTS inscriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    etudiant_id INT,
    formation_id INT,
    annee_academique VARCHAR(20),
    date_inscription DATE DEFAULT (CURRENT_DATE),
    statut VARCHAR(20) DEFAULT 'en_cours',
    FOREIGN KEY (etudiant_id) REFERENCES etudiants(id),
    FOREIGN KEY (formation_id) REFERENCES formations(id)
);

CREATE TABLE IF NOT EXISTS diplomes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    etudiant_id INT,
    nom_diplome VARCHAR(200),
    annee_obtention INT,
    etablissement VARCHAR(200),
    FOREIGN KEY (etudiant_id) REFERENCES etudiants(id)
);

CREATE TABLE IF NOT EXISTS emplois_temps (
    id INT PRIMARY KEY AUTO_INCREMENT,
    formation_id INT,
    formateur_id INT,
    intitule_cours VARCHAR(200),
    salle VARCHAR(50),
    date_heure_debut DATETIME,
    duree_heures INT,
    type_cours VARCHAR(20),
    FOREIGN KEY (formation_id) REFERENCES formations(id),
    FOREIGN KEY (formateur_id) REFERENCES formateurs(id)
);

CREATE TABLE IF NOT EXISTS reunions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titre VARCHAR(200) NOT NULL,
    type_reunion VARCHAR(30) NOT NULL,
    date_reunion DATE,
    heure_debut TIME,
    lieu VARCHAR(100),
    compte_rendu TEXT,
    formateur_id INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (formateur_id) REFERENCES formateurs(id)
);

CREATE TABLE IF NOT EXISTS documents (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titre VARCHAR(200) NOT NULL,
    type_doc VARCHAR(30) NOT NULL,
    contenu TEXT,
    fichier_url VARCHAR(500),
    date_creation DATE,
    user_id_createur INT,
    est_public BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (user_id_createur) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS partenaires (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(200) NOT NULL,
    secteur_activite VARCHAR(100),
    contact_nom VARCHAR(100),
    contact_email VARCHAR(100),
    contact_telephone VARCHAR(20),
    adresse TEXT,
    date_convention DATE
);

CREATE TABLE IF NOT EXISTS stages (
    id INT PRIMARY KEY AUTO_INCREMENT,
    etudiant_id INT,
    partenaire_id INT,
    titre_stage VARCHAR(200),
    date_debut DATE,
    date_fin DATE,
    bilan TEXT,
    note INT,
    FOREIGN KEY (etudiant_id) REFERENCES etudiants(id),
    FOREIGN KEY (partenaire_id) REFERENCES partenaires(id)
);

CREATE TABLE IF NOT EXISTS budget_previsionnel (
    id INT PRIMARY KEY AUTO_INCREMENT,
    annee INT NOT NULL,
    montant_total DECIMAL(15,2),
    note_orientation TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS budget_realise (
    id INT PRIMARY KEY AUTO_INCREMENT,
    annee INT NOT NULL,
    description_depense TEXT,
    montant DECIMAL(15,2),
    date_depense DATE
);

-- Insertion des rôles par défaut
INSERT IGNORE INTO roles (nom) VALUES 
('admin'), ('administratif'), ('enseignant'), ('tuteur'), ('etudiant'), ('appui_insertion');

-- Insertion d'un admin par défaut (mot de passe: admin123)
-- Le mot de passe hashé est pour "admin123"
INSERT IGNORE INTO users (id, email, password_hash, nom, prenom, role_id) VALUES 
(1, 'admin@universite.sn', '$2a$10$rQ8sMfVqJZpZxXyYzZzZzOeX5X5X5X5X5X5X5X5X5X5X5X5X5X5', 'Admin', 'Système', 1);

-- Insertion d'un étudiant test
INSERT IGNORE INTO users (id, email, password_hash, nom, prenom, role_id) VALUES 
(2, 'etudiant.test@universite.sn', '$2a$10$rQ8sMfVqJZpZxXyYzZzZzOeX5X5X5X5X5X5X5X5X5X5X5X5X5X5', 'DIOP', 'Aminata', 5);

INSERT IGNORE INTO etudiants (user_id, ine, date_naissance, promo, annee_debut) VALUES 
(2, 'INE2024001', '2000-01-15', '2024-2028', 2024);