USE forrage;


INSERT INTO statut (name_status) VALUES
( 'Demande crée'),
('Demande devis étude'),
( 'Demande devis forrage'),
( 'Devis accepté'),
( 'Forrage en cours'),
( 'Demande clôturée');
-- =========================
-- REGION
-- =========================
INSERT INTO region(libelle) VALUES
('Analamanga'),
('Vakinankaratra'),
('Atsinanana');

-- =========================
-- DISTRICT
-- =========================
INSERT INTO district(libelle, id_region) VALUES
('Antananarivo Renivohitra', 1),
('Avaradrano', 1),
('Antsirabe I', 2),
('Toamasina I', 3);

-- =========================
-- COMMUNE
-- =========================
INSERT INTO commune(libelle, id_district) VALUES
('Antananarivo', 1),
('Ambohidratrimo', 2),
('Antsirabe', 3),
('Toamasina', 4);

-- =========================
-- CLIENT
-- =========================
INSERT INTO client(nom_client, adresse) VALUES
('Rakoto Jean', 'Ambohijatovo'),
('Rasoanaivo Marie', 'Ankorondrano'),
('Randria Paul', 'Antsirabe Centre'),
('Rabe Harena', 'Toamasina Bazary Be'),
('Razanakoto Lova', 'Talatamaty');

-- =========================
-- DEMANDE
-- =========================
INSERT INTO demande(
    id_client,
    date_creation,
    reference,
    id_commune,
    lieu
) VALUES
(1, '2026-05-01 08:15:23', 'DEM-2026-001', 1, 'Ambohijatovo'),
(2, '2026-05-01 10:42:11', 'DEM-2026-002', 2, 'Talatamaty'),
(3, '2026-05-02 14:05:37', 'DEM-2026-003', 3, 'Mahazoarivo'),
(4, '2026-05-03 09:28:44', 'DEM-2026-004', 4, 'Tanambao'),
(5, '2026-05-04 16:51:09', 'DEM-2026-005', 2, 'Ivato');

-- =========================
-- STATUS DEMANDE
-- =========================
INSERT INTO status_demande(
    id_demande,
    id_status,
    date_status
) VALUES
(1, 1, '2026-05-01 08:20:15'),
(2, 2, '2026-05-01 11:00:42'),
(3, 3, '2026-05-02 14:30:10'),
(4, 4, '2026-05-03 10:12:55'),
(5, 5, '2026-05-04 17:05:33');