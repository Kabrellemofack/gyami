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
('Photographe', 2, '7h – 14h'),
('Ravitaillement Eau', 6, '9h – 13h'),
('Check équipe', 2, '7h – 9h'),
('Ouverture canoë', 1, '8h30 – 10h'),
('Base + aide ravito + canoë', 3, '8h30 – 13h30'),
('Buvette', 5, '7h – 15h'),
('Canoë', 4, '9h – 10h30'),
('Check équipe au gué', 1, '9h – 10h'),
('Chronométrage', 6, '9h30 / 10h15 / 13h30'),
('Digue 1 en dessous Barlet', 1, '9h – 11h'),
('Digue 2 en dessous Barlet', 1, '9h – 11h'),
('Eau Barlet', 3, '9h – 13h'),
('Eau gué de la roche + ravito', 1, '9h – 13h'),
('Eau gué de la roche digue', 3, '9h – 13h'),
('Eau gué + fermeture', 1, '9h – 13h30'),
('Eau île de Chandiat + digues', 1, '9h – 13h30'),
('Ouverture et fermeture moto', 2, '9h – 13h30'),
('Ouverture et fermeture quad secours', 1, '9h – 13h30'),
('Rangement gilets et pagaie', 2, '12h – 14h'),
('Responsable gué de la roche + dossard', 1, '9h – 13h30'),
('Vérification gilet', 1, '7h – 9h');





ALTER SEQUENCE poste_id_seq RESTART WITH 13;



-- Insertion de 5 bénévoles (le matricule est généré automatiquement par le trigger)



INSERT INTO benevole (Nom, Prenom, Date_Naissance, Telephone, Mail, type_benevole) VALUES

('Diabaté', 'Aminata', '2000-03-15', '061234567', 'aminata.dia@example.com', TRUE),
('Nguyen', 'Lucas', '1998-12-01', '078654321', 'lucas.nguyen@example.com', FALSE),
('Martins', 'Inès', '2001-06-22', '072345678', 'ines.martins@example.com', TRUE),
('Diallo', 'Mohamed', '1999-09-10', '069876543', 'mohamed.d@example.com', FALSE),
('Rossi', 'Clara', '2002-01-30', '060112233', 'clara.rossi@example.com', TRUE),
('Bardet', 'Christian', '1997-12-10', '0800433218', 'christian.bardet@example.com', TRUE),
('mere carine', 'Belle', '1960-05-05', '0300133890', 'belle.merecarine@example.com', TRUE),
('Dupuy', 'Sébastien', '1992-08-14', '0486379402', 'sebastien.dupuy@example.com', FALSE),
('carine', 'Voisine', '2001-12-08', '0354235116', 'voisine.carine@example.com', TRUE),
('Bessaguet', 'Marine', '1961-01-03', '0659407816', 'marine.bessaguet@example.com', TRUE),
('Marie', 'Pierre', '1959-10-16', '0295931034', 'pierre.marie@example.com', TRUE),
('Duprat', 'Celine', '1959-11-10', '0616475255', 'celine.duprat@example.com', TRUE),
('Alais', 'Sophie', '1968-09-07', '0119283276', 'sophie.alais@example.com', TRUE),
('Veyriras', 'Nicole', '1972-10-18', '0650305641', 'nicole.veyriras@example.com', FALSE),
('Alais', 'Francois', '1968-10-14', '0437672423', 'francois.alais@example.com', TRUE),
('Jaujou', 'Hervé', '2005-02-14', '0196965328', 'herve.jaujou@example.com', TRUE),
('France Wujek', 'Mrie', '1988-01-05', '0501226916', 'mrie.francewujek@example.com', TRUE),
('Guillaumin', 'Christelle', '1980-05-25', '0584801845', 'christelle.gguillaumin@example.com', TRUE),
('Guillaumin', 'Laurent', '1962-01-07', '0262704828', 'laurent.gguillaumin@example.com', TRUE),
('Caille', 'Michel', '1961-09-01', '0389325288', 'michel.caille@example.com', TRUE),
('Bechu', 'Pascal', '1985-04-03', '0416751732', 'pascal.bechu@example.com', FALSE),
('Jaujou', 'Claudine', '1979-10-10', '0359866476', 'claudine.jaujou@example.com', TRUE),
('Coste', 'Sophie', '1967-05-27', '0598942159', 'sophie.coste@example.com', TRUE),
('mandon', 'Julien', '1995-06-12', '0122007744', 'julien.mandon@example.com', FALSE),
('Lanet', 'Pascaline', '2000-11-06', '0644332211', 'pascaline.lanet@example.com', TRUE);