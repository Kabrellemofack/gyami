CREATE TABLE Benevole(
   Matricule VARCHAR(250),
   Nom VARCHAR(150) NOT NULL,
   Prenom VARCHAR(250) NOT NULL,
   Date_Naissance DATE NOT NULL,
   Telephone CHAR(9),
   Mail VARCHAR(150) NOT NULL,
   type_benevole BOOLEAN NOT NULL,
   PRIMARY KEY(Matricule)
);

CREATE TABLE Permis_de_conduire(
   Num_Permis VARCHAR(250),
   Date_delivrance DATE NOT NULL,
   Lieu_delivrance VARCHAR(50),
   Matricule VARCHAR(250) NOT NULL,
   PRIMARY KEY(Num_Permis),
   UNIQUE(Matricule),
   FOREIGN KEY(Matricule) REFERENCES Benevole(Matricule)
);

CREATE TABLE Competition(
   Num_competition VARCHAR(150),
   Nom VARCHAR(250) NOT NULL,
   Qte_Materiel INTEGER NOT NULL,
   Type_Competition VARCHAR(250) NOT NULL,
   Reglement TEXT NOT NULL,
   PRIMARY KEY(Num_competition)
);

CREATE TABLE Poste(
   id SERIAL PRIMARY KEY,
   Nom VARCHAR(150) NOT NULL,
   Nombre_de_places INTEGER NOT NULL,
   Horaire_d_intervention VARCHAR(150) NOT NULL
);

CREATE TABLE Equipe(
   Matricule VARCHAR(50),
   Dossard INTEGER NOT NULL,
   nb_plateaux_repas INTEGER NOT NULL,
   etat VARCHAR(50) NOT NULL,
   Date_d_inscription DATE NOT NULL,
   Num_competition VARCHAR(150) NOT NULL,
   PRIMARY KEY(Matricule),
   UNIQUE(Num_competition),
   FOREIGN KEY(Num_competition) REFERENCES Competition(Num_competition)
);

CREATE TABLE compte(
   id_compte SERIAL,
   email VARCHAR(50) NOT NULL,
   empreinte_mdp VARCHAR(68) NOT NULL,
   pseudo VARCHAR(25) NOT NULL,
   role_admin BOOLEAN NOT NULL DEFAULT FALSE,
   PRIMARY KEY(id_compte),
   UNIQUE(email),
   UNIQUE(pseudo)
);

CREATE TABLE actualite(
   idAdmin VARCHAR(50),
   titreActualite VARCHAR(50) NOT NULL,
   Description VARCHAR(8000),
   Matricule VARCHAR(250) NOT NULL,
   PRIMARY KEY(idAdmin),
   FOREIGN KEY(Matricule) REFERENCES Benevole(Matricule)
);

CREATE TABLE Participant(
   Matricule VARCHAR(150),
   Nom VARCHAR(250) NOT NULL,
   Prenom VARCHAR(250) NOT NULL,
   Date_naissance DATE NOT NULL,
   tel CHAR(9) NOT NULL,
   Adresse VARCHAR(150) NOT NULL,
   Mail VARCHAR(150) NOT NULL,
   Categorie VARCHAR(150) NOT NULL,
   Pieces_jointes VARCHAR(250) NOT NULL,
   Numero_depuce INTEGER NOT NULL,
   Matricule_1 VARCHAR(50) NOT NULL,
   PRIMARY KEY(Matricule),
   FOREIGN KEY(Matricule_1) REFERENCES Equipe(Matricule)
);

CREATE TABLE Epreuve(
   Num_Epreuve VARCHAR(150),
   Point_Depart VARCHAR(250) NOT NULL,
   Point_d_arrivée VARCHAR(250) NOT NULL,
   HeureDepart TIME NOT NULL,
   Tarif NUMERIC(15,2) NOT NULL,
   NbPlacesmaxi INTEGER NOT NULL,
   DateLimite DATE NOT NULL,
   Num_competition VARCHAR(150) NOT NULL,
   PRIMARY KEY(Num_Epreuve),
   FOREIGN KEY(Num_competition) REFERENCES Competition(Num_competition)
);

CREATE TABLE Resultat(
   id_resultat VARCHAR(50),
   temps_final INTEGER,
   numPuce INTEGER NOT NULL,
   Num_Epreuve VARCHAR(150) NOT NULL,
   PRIMARY KEY(id_resultat),
   FOREIGN KEY(Num_Epreuve) REFERENCES Epreuve(Num_Epreuve)
);

CREATE TABLE Occuper(
   Matricule VARCHAR(250),
   id INTEGER,
   horaire TIME NOT NULL,
   PRIMARY KEY(Matricule, id),
   FOREIGN KEY(Matricule) REFERENCES Benevole(Matricule),
   FOREIGN KEY(id) REFERENCES Poste(id)
);
CREATE TABLE galerie (
    id BIGSERIAL PRIMARY KEY,
    nom_section VARCHAR(150) NOT NULL,
    chemin_image TEXT NOT NULL
);
