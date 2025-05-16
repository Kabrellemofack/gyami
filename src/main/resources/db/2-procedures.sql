
-- Supprime tous les triggers du schema

DO
$code$
   DECLARE
      r RECORD;
   BEGIN
      FOR r IN
         SELECT 'DROP TRIGGER ' || trigger_name || ' ON ' || event_object_table AS sql
			FROM information_schema.triggers t
            WHERE trigger_schema = CURRENT_SCHEMA
            GROUP BY event_object_table, trigger_name
            LOOP
               EXECUTE r.sql;
            END LOOP;
   END;
$code$;


-- Supprime toutes les fonctions du schema

DO
$code$
DECLARE
	r RECORD;
BEGIN
	FOR r IN
		SELECT 'DROP FUNCTION ' || ns.nspname || '.' || proname
            || '(' || oidvectortypes(proargtypes) || ')' AS sql
		FROM pg_proc INNER JOIN pg_namespace ns ON (pg_proc.pronamespace = ns.oid)
		WHERE ns.nspname = current_schema
	LOOP
		EXECUTE r.sql;
	END LOOP;
END;
$code$;


-- Fonctions



-- Triggers
-- Création de la séquence pour générer les matricules
CREATE SEQUENCE matricule_seq START 1;
-- Fonction de génération de matricule
CREATE OR REPLACE FUNCTION generer_matricule()
RETURNS TEXT AS $$
DECLARE
    num INTEGER;
BEGIN
    num := nextval('matricule_seq');
    RETURN 'BNV' || LPAD(num::TEXT, 3, '0');
END;
$$ LANGUAGE plpgsql;


-- Fonction de trigger pour affecter automatiquement le matricule
CREATE OR REPLACE FUNCTION assigner_matricule()
RETURNS TRIGGER AS $$
BEGIN
    IF NEW.Matricule IS NULL THEN
        NEW.Matricule := generer_matricule();
    END IF;
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Création du trigger
CREATE TRIGGER trig_auto_matricule
BEFORE INSERT ON Benevole
FOR EACH ROW
EXECUTE FUNCTION assigner_matricule();