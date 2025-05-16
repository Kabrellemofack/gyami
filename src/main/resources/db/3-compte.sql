-------
-- Ajout d'extension à PostgreSQL
-------
DROP EXTENSION IF EXISTS pgcrypto;
CREATE EXTENSION IF NOT EXISTS pgcrypto WITH SCHEMA public;


-------
-- compte
-------

INSERT INTO compte (id_compte, pseudo, empreinte_mdp, email, role_admin ) VALUES
( 1, 'admin', crypt( 'admin', gen_salt('bf')), 'admin@mail.com', TRUE ),
( 2, 'max', crypt('max', gen_salt('bf')), 'max@mail.com', FALSE ),
( 3, 'mika', crypt('mika', gen_salt('bf')), 'mika@mail.com', FALSE ),
( 4, 'tom', crypt('tom', gen_salt('bf')), 'tom@mail.com', FALSE ),
( 5, 'eva', crypt('eva', gen_salt('bf')), 'eva@mail.com', FALSE );

ALTER TABLE compte      ALTER COLUMN id_compte     RESTART WITH 10;

INSERT INTO poste (nom, nombre_de_places, horaire_d_intervention) VALUES
('Parking voiture et vélo', 2, '7h – 9h'),
('Remise des dossards', 4, '7h – 9h'),
('Signaleur', 37, '8h30 – 13h30'),
('Ravitaillement', 6, '9h – 13h'),
('Sécurité sur eau', 6, '9h – 10h30'),
('Chronométrage même poste pour les 2 bols', 6, '9h30 / 10h15 / 13h30'),
('Moto (fermeture)', 2, '9h – 13h30'),
('Buvette (prévoir relais)', 5, '7h – 15h'),
('Repas', 3, '12h – 14h'),
('Récupérer les dossards et puces', 1, '12h – 13h30'),
('Photographe', 2, '7h – 14h');


ALTER SEQUENCE poste_id_seq RESTART WITH 13;



-- Insertion de 5 bénévoles (le matricule est généré automatiquement par le trigger)
INSERT INTO benevole (Nom, Prenom, Date_Naissance, Telephone, Mail, type_benevole) VALUES
('Diabaté', 'Aminata', '2000-03-15', '061234567', 'aminata.dia@example.com', TRUE),
('Nguyen', 'Lucas', '1998-12-01', '078654321', 'lucas.nguyen@example.com', FALSE),
('Martins', 'Inès', '2001-06-22', '072345678', 'ines.martins@example.com', TRUE),
('Diallo', 'Mohamed', '1999-09-10', '069876543', 'mohamed.d@example.com', FALSE),
('Rossi', 'Clara', '2002-01-30', '060112233', 'clara.rossi@example.com', TRUE);
