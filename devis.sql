USE forrage;
CREATE TABLE type_devis(
    id_type INT PRIMARY KEY AUTO_INCREMENT,
    libelle VARCHAR(20)
);

CREATE TABLE devis(
    id_devis INT PRIMARY KEY AUTO_INCREMENT,
    id_demande INT,
    date_creation DATETIME,
    id_type INT,
    FOREIGN KEY (id_type) REFERENCES type_devis(id_type),
    FOREIGN KEY (id_demande) REFERENCES demande(id)
);

CREATE TABLE detail_devis(
    id_detail INT PRIMARY KEY AUTO_INCREMENT,
    id_devis INT,
    designation VARCHAR(50),
    quantite DECIMAL(10,2),
    pu DECIMAL(10,2),
    FOREIGN KEY (id_devis) REFERENCES devis(id_devis)
);

