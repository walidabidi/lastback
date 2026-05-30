-- ============================================================
-- Initialisation de la base assurance_db
-- ============================================================
CREATE DATABASE IF NOT EXISTS assurance_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE assurance_db;

-- ============================================================
-- Tables indépendantes (sans FK)
-- ============================================================

CREATE TABLE IF NOT EXISTS role (
    id   INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS agence (
    Id     BIGINT AUTO_INCREMENT PRIMARY KEY,
    code   BIGINT       NOT NULL,
    local  VARCHAR(255) NOT NULL,
    nom    VARCHAR(255) NOT NULL,
    prenom VARCHAR(255) NOT NULL,
    tel    VARCHAR(50)  NOT NULL,
    email  VARCHAR(255) NOT NULL,
    actif  INT          NOT NULL
) ENGINE=InnoDB;

-- Tarifs assurance privée (clé naturelle MF)
CREATE TABLE IF NOT EXISTS assurance (
    MF        INT            NOT NULL PRIMARY KEY,
    AWA       INT            NOT NULL,
    Assitance INT            NOT NULL,
    VOL       DOUBLE         NOT NULL,
    INcen     DOUBLE         NOT NULL,
    IndAcc    INT            NOT NULL,
    PTA       INT            NOT NULL,
    BGL       DOUBLE         NOT NULL,
    CP        INT            NOT NULL,
    Taxe      DOUBLE         NOT NULL,
    FG        DOUBLE         NOT NULL,
    FSSR      INT            NOT NULL,
    TBGL      INT            NOT NULL
) ENGINE=InnoDB;

-- Tarifs assurance commerciale
CREATE TABLE IF NOT EXISTS commerciale (
    MF        INT    NOT NULL PRIMARY KEY,
    CAS       INT    NOT NULL,
    Assitance INT    NOT NULL,
    VOL       DOUBLE NOT NULL,
    INcen     DOUBLE NOT NULL,
    IndAcc    INT    NOT NULL,
    PTA       INT    NOT NULL,
    BGL       DOUBLE NOT NULL,
    CP        INT    NOT NULL,
    Taxe      DOUBLE NOT NULL,
    FG        DOUBLE NOT NULL,
    FSSR      INT    NOT NULL,
    TBGL      INT    NOT NULL
) ENGINE=InnoDB;

-- Tarifs assurance taxi
CREATE TABLE IF NOT EXISTS taxi (
    MF        INT    NOT NULL PRIMARY KEY,
    Assitance INT    NOT NULL,
    Rc        DOUBLE NOT NULL,
    CAS       INT    NOT NULL,
    VOL       DOUBLE NOT NULL,
    INcen     DOUBLE NOT NULL,
    IndAcc    INT    NOT NULL,
    PTA       INT    NOT NULL,
    CP        INT    NOT NULL,
    Taxe      DOUBLE NOT NULL,
    FG        DOUBLE NOT NULL,
    FSSR      INT    NOT NULL,
    TBGL      INT    NOT NULL
) ENGINE=InnoDB;

-- Barème chevaux fiscaux
CREATE TABLE IF NOT EXISTS chevaux (
    CV  INT    NOT NULL PRIMARY KEY,
    RC  DOUBLE NOT NULL,
    RC1 DOUBLE NOT NULL
) ENGINE=InnoDB;

-- Classes bonus/malus
CREATE TABLE IF NOT EXISTS classe (
    IdClasse INT AUTO_INCREMENT PRIMARY KEY,
    Taux     DOUBLE NOT NULL
) ENGINE=InnoDB;

-- ============================================================
-- Tables avec dépendances (FK)
-- ============================================================

-- Agent (utilisateur de l'application)
CREATE TABLE IF NOT EXISTS agent (
    Id       BIGINT       AUTO_INCREMENT PRIMARY KEY,
    cin      BIGINT       NOT NULL,
    nom      VARCHAR(255) NOT NULL,
    prenom   VARCHAR(255) NOT NULL,
    username VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    actif    INT          NOT NULL,
    agence_Id BIGINT,
    CONSTRAINT fk_agent_agence FOREIGN KEY (agence_Id) REFERENCES agence (Id)
) ENGINE=InnoDB;

-- Table de jointure Agent <-> Role (ManyToMany)
CREATE TABLE IF NOT EXISTS agent_roles (
    agent_id BIGINT NOT NULL,
    role_id  INT    NOT NULL,
    PRIMARY KEY (agent_id, role_id),
    CONSTRAINT fk_agent_roles_agent FOREIGN KEY (agent_id) REFERENCES agent (Id),
    CONSTRAINT fk_agent_roles_role  FOREIGN KEY (role_id)  REFERENCES role  (id)
) ENGINE=InnoDB;

-- Client
CREATE TABLE IF NOT EXISTS client (
    Id        BIGINT       AUTO_INCREMENT PRIMARY KEY,
    cin       BIGINT       NOT NULL,
    nom       VARCHAR(255) NOT NULL,
    prenom    VARCHAR(255) NOT NULL,
    classe    INT          NOT NULL,
    actif     INT          NOT NULL,
    agence_Id BIGINT,
    CONSTRAINT fk_client_agence FOREIGN KEY (agence_Id) REFERENCES agence (Id)
) ENGINE=InnoDB;

-- Voiture
CREATE TABLE IF NOT EXISTS voiture (
    Id        BIGINT       AUTO_INCREMENT PRIMARY KEY,
    matricule VARCHAR(255) NOT NULL,
    prix      DOUBLE       NOT NULL,
    type      VARCHAR(20)  NOT NULL COMMENT 'privee | commerciale | taxi',
    nbplace   INT          NOT NULL,
    bgl       INT          NOT NULL,
    assist    INT          NOT NULL,
    cv        INT          NOT NULL,
    MF        INT          NOT NULL,
    client_Id BIGINT,
    CONSTRAINT fk_voiture_client FOREIGN KEY (client_Id) REFERENCES client (Id)
) ENGINE=InnoDB;

-- ============================================================
-- Données initiales
-- ============================================================

-- Roles initiaux (requis avant tout login)
INSERT IGNORE INTO role (id, name) VALUES (1, 'User'), (2, 'Admin');