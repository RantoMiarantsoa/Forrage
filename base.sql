CREATE DATABASE forrage;



CREATE TABLE statut (
    id INT  PRIMARY KEY AUTO_INCREMENT,
    name_status VARCHAR(255)
);

CREATE TABLE region(
    id_region INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(50)
);
CREATE TABLE client(
    id_client INT PRIMARY KEY AUTO_INCREMENT,
    nom_client VARCHAR(100),
    adresse VARCHAR(100)
);
CREATE TABLE district(
    id_district INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(50),
    id_region INT,
    FOREIGN KEY id_region REFERENCES region(id_region)
);

CREATE TABLE commune(
    id_commune INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(50),
    id_district INT,
    FOREIGN KEY id_district REFERENCES district(id_district)
);
CREATE TABLE demande (
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_client INT,
    date_creation DATETIME,
    reference VARCHAR(20) UNIQUE,
    id_commune INT,
    lieu VARCHAR(50),
    FOREIGN KEY id_commune REFERENCES commune(id_commune),
    FOREIGN KEY id_client REFERENCES client(id_client)
);
CREATE TABLE status_demande(
    id INT PRIMARY KEY AUTO_INCREMENT,
    id_demande  INT,
    id_status INT,
    date_status DATETIME,
    FOREIGN KEY id_demande REFERENCES demande(id),
    FOREIGN KEY id_status REFERENCES statut(id)
    );





























































































































































    
