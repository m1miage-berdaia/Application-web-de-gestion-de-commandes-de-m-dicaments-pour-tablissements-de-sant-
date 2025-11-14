-- src/main/resources/data.sql
-- Idempotent initialization without explicit transaction boundaries
SET search_path = public;

-- Truncate join/child tables first to avoid FK errors.
-- NOTE: TRUNCATE may need higher privileges. If it fails, see alternative below.
TRUNCATE
    substance_entity_specialites,
  prescription_entity_specialites,
  indisponibilite_entity,
  reference_entity,
  specialite_entity,
  substance_entity,
  prescription_entity,
  groupe_generique_entity,
  etablissement_entity
RESTART IDENTITY CASCADE;

-- 1) groupe_generique_entity (parents)
INSERT INTO public.groupe_generique_entity (id_groupe, libelle_groupe) VALUES
                                                                           (1, 'Groupe Générique A'),
                                                                           (2, 'Groupe Générique B'),
                                                                           (3, 'Groupe Générique C');

-- 2) specialite_entity (references groupe_generique_entity)
INSERT INTO public.specialite_entity
(cis, type_generique, id_groupe, description, forme_pharmaceutique, titulaire, voie_d_administration)
VALUES
    (2001, 0, 1, 'Spécialité exemple 1', 'Comprimé', 'Titulaire 1', 'Orale'),
    (2002, 1, 2, 'Spécialité exemple 2', 'Sirop', 'Titulaire 2', 'Orale'),
    (2003, 2, 3, 'Spécialité exemple 3', 'Injection', 'Titulaire 3', 'Parentérale');

-- 3) substance_entity (independent)
INSERT INTO public.substance_entity
(code_substance, dosage, nom_substance, reference, nature)
VALUES
    (4001, '500 mg', 'Substance A', 'Ref A', 0),
    (4002, '250 mg', 'Substance B', 'Ref B', 1),
    (4003, '100 mg/mL', 'Substance C', 'Ref C', 0);

-- 4) reference_entity (references specialite_entity)
INSERT INTO public.reference_entity
(cip, cis, prix, stock_logique, stock_physique, libelle_reference)
VALUES
    (3001001, 2001, 12.50, 100, 95, 'Réf 1 pour spécialité 2001'),
    (3001002, 2002, 7.20, 50, 48, 'Réf 2 pour spécialité 2002'),
    (3001003, 2003, 25.00, 20, 20, 'Réf 3 pour spécialité 2003');

-- 5) prescription_entity (parent)
INSERT INTO public.prescription_entity ("condition") VALUES
                                                         ('CONDITION_A'),
                                                         ('CONDITION_B'),
                                                         ('CONDITION_C');

-- 6) join tables (both sides now exist)
INSERT INTO public.substance_entity_specialites (specialites_cis, substances_code_substance) VALUES
                                                                                                 (2001, 4001),
                                                                                                 (2002, 4002),
                                                                                                 (2003, 4003);

INSERT INTO public.prescription_entity_specialites (specialites_cis, prescriptions_condition) VALUES
                                                                                                  (2001, 'CONDITION_A'),
                                                                                                  (2002, 'CONDITION_B'),
                                                                                                  (2003, 'CONDITION_C');

-- 7) etablissement_entity
INSERT INTO public.etablissement_entity
(siret, code_postal, type_etablissement, nom_etablissement, adresse, email)
VALUES
    (10000000000001, 75001, 1, 'Etablissement 1', '1 Rue Example, Paris', 'contact1@example.com'),
    (10000000000002, 69001, 2, 'Etablissement 2', '2 Rue Exemple, Lyon', 'contact2@example.com'),
    (10000000000003, 13001, 3, 'Etablissement 3', '3 Rue Exemple, Marseille', 'contact3@example.com');

-- 8) indisponibilite_entity (children referencing specialite_entity)
INSERT INTO public.indisponibilite_entity (id_indisponibilite, date_debut, date_fin, statut, cis) VALUES
                                                                                                      (DEFAULT, DATE '2025-12-01', DATE '2025-12-10', 1, 2001),
                                                                                                      (DEFAULT, DATE '2026-01-05', DATE '2026-01-12', 2, 2002),
                                                                                                      (DEFAULT, DATE '2026-03-01', DATE '2026-03-03', 0, 2003);
