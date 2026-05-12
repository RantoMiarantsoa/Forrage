
ALTER TABLE devis
ADD COLUMN id_type INT;
ALTER TABLE devis
ADD CONSTRAINT fk_devis_type
FOREIGN KEY (id_type)
REFERENCES type_devis(id_type);