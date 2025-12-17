-- ================================
-- PI-GROMED - Enhanced Test Dataset
-- 20+ entries per table
-- ================================
SET search_path = public;

-- Truncate all tables
TRUNCATE
    ligne_commande_entity,
    commande_entity,
    employe_entity,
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

-- ================================
-- 1) GROUPE GENERIQUE (20 entries)
-- ================================
INSERT INTO public.groupe_generique_entity (id_groupe, libelle_groupe) VALUES
                                                                           (1, 'Groupe Antalgiques'),
                                                                           (2, 'Groupe Antibiotiques'),
                                                                           (3, 'Groupe Anti-inflammatoires'),
                                                                           (4, 'Groupe Antihypertenseurs'),
                                                                           (5, 'Groupe Antidiabétiques'),
                                                                           (6, 'Groupe Anticoagulants'),
                                                                           (7, 'Groupe Bronchodilatateurs'),
                                                                           (8, 'Groupe Antihistaminiques'),
                                                                           (9, 'Groupe Antidépresseurs'),
                                                                           (10, 'Groupe Antiviraux'),
                                                                           (11, 'Groupe Corticoïdes'),
                                                                           (12, 'Groupe Diurétiques'),
                                                                           (13, 'Groupe Bêta-bloquants'),
                                                                           (14, 'Groupe Statines'),
                                                                           (15, 'Groupe Inhibiteurs de pompe à protons'),
                                                                           (16, 'Groupe Antiépileptiques'),
                                                                           (17, 'Groupe Anxiolytiques'),
                                                                           (18, 'Groupe Antiparkinsoniens'),
                                                                           (19, 'Groupe Immunosuppresseurs'),
                                                                           (20, 'Groupe Antifongiques');

-- ================================
-- 2) SPECIALITE (25 entries)
-- ================================
INSERT INTO public.specialite_entity
(cis, type_generique, id_groupe, description, forme_pharmaceutique, titulaire, voie_d_administration)
VALUES
    -- Antalgiques
    (2001, 0, 1, 'Paracétamol 500mg', 'Comprimé', 'Laboratoire Sanofi', 'Orale'),
    (2002, 1, 1, 'Ibuprofène 400mg', 'Comprimé', 'Laboratoire Biogaran', 'Orale'),
    (2003, 0, 1, 'Codéine 30mg', 'Comprimé', 'Laboratoire Zentiva', 'Orale'),

    -- Antibiotiques
    (2004, 0, 2, 'Amoxicilline 1g', 'Gélule', 'Laboratoire Mylan', 'Orale'),
    (2005, 1, 2, 'Azithromycine 250mg', 'Comprimé', 'Laboratoire Teva', 'Orale'),
    (2006, 0, 2, 'Ciprofloxacine 500mg', 'Comprimé', 'Laboratoire Arrow', 'Orale'),

    -- Anti-inflammatoires
    (2007, 0, 3, 'Diclofénac 50mg', 'Comprimé', 'Laboratoire Sandoz', 'Orale'),
    (2008, 1, 3, 'Naproxène 550mg', 'Comprimé', 'Laboratoire EG', 'Orale'),

    -- Antihypertenseurs
    (2009, 0, 4, 'Ramipril 5mg', 'Comprimé', 'Laboratoire Krka', 'Orale'),
    (2010, 1, 4, 'Amlodipine 10mg', 'Comprimé', 'Laboratoire Actavis', 'Orale'),
    (2011, 0, 4, 'Losartan 50mg', 'Comprimé', 'Laboratoire Ratiopharm', 'Orale'),

    -- Antidiabétiques
    (2012, 0, 5, 'Metformine 850mg', 'Comprimé', 'Laboratoire Merck', 'Orale'),
    (2013, 1, 5, 'Gliclazide 60mg', 'Comprimé', 'Laboratoire Servier', 'Orale'),

    -- Anticoagulants
    (2014, 0, 6, 'Warfarine 5mg', 'Comprimé', 'Laboratoire Bristol Myers', 'Orale'),
    (2015, 1, 6, 'Rivaroxaban 20mg', 'Comprimé', 'Laboratoire Bayer', 'Orale'),

    -- Bronchodilatateurs
    (2016, 0, 7, 'Salbutamol 100µg', 'Inhalateur', 'Laboratoire GSK', 'Inhalation'),
    (2017, 1, 7, 'Formotérol 12µg', 'Inhalateur', 'Laboratoire AstraZeneca', 'Inhalation'),

    -- Antihistaminiques
    (2018, 0, 8, 'Cétirizine 10mg', 'Comprimé', 'Laboratoire Pfizer', 'Orale'),
    (2019, 1, 8, 'Loratadine 10mg', 'Comprimé', 'Laboratoire Schering-Plough', 'Orale'),

    -- Antidépresseurs
    (2020, 0, 9, 'Fluoxétine 20mg', 'Gélule', 'Laboratoire Lilly', 'Orale'),
    (2021, 1, 9, 'Sertraline 50mg', 'Comprimé', 'Laboratoire Zoloft', 'Orale'),

    -- Antiviraux
    (2022, 0, 10, 'Aciclovir 200mg', 'Comprimé', 'Laboratoire GSK', 'Orale'),
    (2023, 1, 10, 'Oseltamivir 75mg', 'Gélule', 'Laboratoire Roche', 'Orale'),

    -- Corticoïdes
    (2024, 0, 11, 'Prednisone 20mg', 'Comprimé', 'Laboratoire Upjohn', 'Orale'),
    (2025, 1, 11, 'Béclométasone 250µg', 'Inhalateur', 'Laboratoire Chiesi', 'Inhalation');

-- ================================
-- 3) SUBSTANCE (25 entries)
-- ================================
INSERT INTO public.substance_entity
(code_substance, dosage, nom_substance, reference, nature)
VALUES
    (4001, '500 mg', 'Paracétamol', 'PA001', 0),
    (4002, '400 mg', 'Ibuprofène', 'IB001', 1),
    (4003, '30 mg', 'Codéine', 'CO001', 0),
    (4004, '1000 mg', 'Amoxicilline', 'AM001', 0),
    (4005, '250 mg', 'Azithromycine', 'AZ001', 1),
    (4006, '500 mg', 'Ciprofloxacine', 'CI001', 0),
    (4007, '50 mg', 'Diclofénac', 'DI001', 0),
    (4008, '550 mg', 'Naproxène', 'NA001', 1),
    (4009, '5 mg', 'Ramipril', 'RA001', 0),
    (4010, '10 mg', 'Amlodipine', 'AM002', 1),
    (4011, '50 mg', 'Losartan', 'LO001', 0),
    (4012, '850 mg', 'Metformine', 'ME001', 0),
    (4013, '60 mg', 'Gliclazide', 'GL001', 1),
    (4014, '5 mg', 'Warfarine', 'WA001', 0),
    (4015, '20 mg', 'Rivaroxaban', 'RI001', 1),
    (4016, '100 µg', 'Salbutamol', 'SA001', 0),
    (4017, '12 µg', 'Formotérol', 'FO001', 1),
    (4018, '10 mg', 'Cétirizine', 'CE001', 0),
    (4019, '10 mg', 'Loratadine', 'LO002', 1),
    (4020, '20 mg', 'Fluoxétine', 'FL001', 0),
    (4021, '50 mg', 'Sertraline', 'SE001', 1),
    (4022, '200 mg', 'Aciclovir', 'AC001', 0),
    (4023, '75 mg', 'Oseltamivir', 'OS001', 1),
    (4024, '20 mg', 'Prednisone', 'PR001', 0),
    (4025, '250 µg', 'Béclométasone', 'BE001', 1);

-- ================================
-- 4) REFERENCE (30 entries)
-- Multiple references per specialite
-- ================================
INSERT INTO public.reference_entity
(cip, cis, prix, stock_logique, stock_physique, libelle_reference)
VALUES
    -- Paracétamol (different package sizes)
    (3001001, 2001, 2.50, 500, 485, 'Paracétamol 500mg - Boîte de 16'),
    (3001002, 2001, 4.80, 300, 290, 'Paracétamol 500mg - Boîte de 30'),

    -- Ibuprofène
    (3001003, 2002, 3.20, 400, 395, 'Ibuprofène 400mg - Boîte de 20'),
    (3001004, 2002, 5.50, 250, 245, 'Ibuprofène 400mg - Boîte de 40'),

    -- Codéine
    (3001005, 2003, 8.90, 100, 98, 'Codéine 30mg - Boîte de 20'),

    -- Amoxicilline
    (3001006, 2004, 6.50, 350, 340, 'Amoxicilline 1g - Boîte de 14'),
    (3001007, 2004, 11.20, 200, 195, 'Amoxicilline 1g - Boîte de 28'),

    -- Azithromycine
    (3001008, 2005, 15.30, 150, 148, 'Azithromycine 250mg - Boîte de 6'),

    -- Ciprofloxacine
    (3001009, 2006, 12.80, 180, 175, 'Ciprofloxacine 500mg - Boîte de 10'),

    -- Diclofénac
    (3001010, 2007, 4.50, 320, 315, 'Diclofénac 50mg - Boîte de 30'),

    -- Naproxène
    (3001011, 2008, 5.80, 280, 275, 'Naproxène 550mg - Boîte de 20'),

    -- Ramipril
    (3001012, 2009, 7.20, 250, 245, 'Ramipril 5mg - Boîte de 28'),
    (3001013, 2009, 12.50, 150, 148, 'Ramipril 5mg - Boîte de 56'),

    -- Amlodipine
    (3001014, 2010, 6.80, 300, 295, 'Amlodipine 10mg - Boîte de 30'),

    -- Losartan
    (3001015, 2011, 9.50, 220, 218, 'Losartan 50mg - Boîte de 28'),

    -- Metformine
    (3001016, 2012, 5.20, 450, 440, 'Metformine 850mg - Boîte de 30'),
    (3001017, 2012, 9.80, 300, 295, 'Metformine 850mg - Boîte de 60'),

    -- Gliclazide
    (3001018, 2013, 11.50, 180, 178, 'Gliclazide 60mg - Boîte de 30'),

    -- Warfarine
    (3001019, 2014, 8.20, 120, 118, 'Warfarine 5mg - Boîte de 30'),

    -- Rivaroxaban
    (3001020, 2015, 65.50, 80, 78, 'Rivaroxaban 20mg - Boîte de 28'),

    -- Salbutamol
    (3001021, 2016, 5.90, 200, 195, 'Salbutamol 100µg - Inhalateur 200 doses'),

    -- Formotérol
    (3001022, 2017, 28.50, 100, 98, 'Formotérol 12µg - Inhalateur 120 doses'),

    -- Cétirizine
    (3001023, 2018, 3.80, 350, 345, 'Cétirizine 10mg - Boîte de 15'),

    -- Loratadine
    (3001024, 2019, 4.20, 300, 295, 'Loratadine 10mg - Boîte de 15'),

    -- Fluoxétine
    (3001025, 2020, 12.80, 150, 148, 'Fluoxétine 20mg - Boîte de 28'),

    -- Sertraline
    (3001026, 2021, 14.50, 130, 128, 'Sertraline 50mg - Boîte de 28'),

    -- Aciclovir
    (3001027, 2022, 6.50, 180, 178, 'Aciclovir 200mg - Boîte de 25'),

    -- Oseltamivir
    (3001028, 2023, 42.50, 60, 58, 'Oseltamivir 75mg - Boîte de 10'),

    -- Prednisone
    (3001029, 2024, 8.90, 140, 138, 'Prednisone 20mg - Boîte de 20'),

    -- Béclométasone
    (3001030, 2025, 18.50, 110, 108, 'Béclométasone 250µg - Inhalateur 200 doses');

-- ================================
-- 5) PRESCRIPTION (20 entries)
-- ================================
INSERT INTO public.prescription_entity ("condition") VALUES
                                                         ('Sur prescription médicale'),
                                                         ('Liste I - Prescription obligatoire'),
                                                         ('Liste II - Prescription recommandée'),
                                                         ('Prescription initiale hospitalière'),
                                                         ('Prescription restreinte'),
                                                         ('Stupéfiant - Prescription sécurisée'),
                                                         ('Prescription de 3 mois maximum'),
                                                         ('Prescription de 6 mois maximum'),
                                                         ('Prescription annuelle'),
                                                         ('Prescription initiale par spécialiste'),
                                                         ('Renouvellement autorisé'),
                                                         ('Non remboursable sans ordonnance'),
                                                         ('Prescription pédiatrique uniquement'),
                                                         ('Prescription gériatrique adaptée'),
                                                         ('Prescription nécessitant surveillance biologique'),
                                                         ('Prescription avec éducation thérapeutique'),
                                                         ('Prescription conditionnée'),
                                                         ('Prescription en cas d''urgence'),
                                                         ('Prescription lors d''épidémie'),
                                                         ('Prescription préventive');

-- ================================
-- 6) JOIN TABLES
-- ================================
INSERT INTO public.substance_entity_specialites (specialites_cis, substances_code_substance) VALUES
                                                                                                 (2001, 4001), (2002, 4002), (2003, 4003), (2004, 4004), (2005, 4005),
                                                                                                 (2006, 4006), (2007, 4007), (2008, 4008), (2009, 4009), (2010, 4010),
                                                                                                 (2011, 4011), (2012, 4012), (2013, 4013), (2014, 4014), (2015, 4015),
                                                                                                 (2016, 4016), (2017, 4017), (2018, 4018), (2019, 4019), (2020, 4020),
                                                                                                 (2021, 4021), (2022, 4022), (2023, 4023), (2024, 4024), (2025, 4025);

INSERT INTO public.prescription_entity_specialites (specialites_cis, prescriptions_condition) VALUES
                                                                                                  (2001, 'Renouvellement autorisé'),
                                                                                                  (2002, 'Renouvellement autorisé'),
                                                                                                  (2003, 'Stupéfiant - Prescription sécurisée'),
                                                                                                  (2004, 'Liste I - Prescription obligatoire'),
                                                                                                  (2005, 'Liste I - Prescription obligatoire'),
                                                                                                  (2006, 'Liste I - Prescription obligatoire'),
                                                                                                  (2007, 'Liste II - Prescription recommandée'),
                                                                                                  (2008, 'Liste II - Prescription recommandée'),
                                                                                                  (2009, 'Prescription de 3 mois maximum'),
                                                                                                  (2010, 'Prescription de 3 mois maximum'),
                                                                                                  (2011, 'Prescription de 3 mois maximum'),
                                                                                                  (2012, 'Prescription de 6 mois maximum'),
                                                                                                  (2013, 'Prescription nécessitant surveillance biologique'),
                                                                                                  (2014, 'Prescription nécessitant surveillance biologique'),
                                                                                                  (2015, 'Prescription initiale par spécialiste'),
                                                                                                  (2016, 'Prescription de 6 mois maximum'),
                                                                                                  (2017, 'Prescription initiale hospitalière'),
                                                                                                  (2018, 'Renouvellement autorisé'),
                                                                                                  (2019, 'Renouvellement autorisé'),
                                                                                                  (2020, 'Prescription initiale par spécialiste'),
                                                                                                  (2021, 'Prescription initiale par spécialiste'),
                                                                                                  (2022, 'Liste II - Prescription recommandée'),
                                                                                                  (2023, 'Prescription lors d''épidémie'),
                                                                                                  (2024, 'Prescription de 3 mois maximum'),
                                                                                                  (2025, 'Prescription de 6 mois maximum');

-- ================================
-- 7) ETABLISSEMENT (20 entries)
-- ================================
INSERT INTO public.etablissement_entity
(siret, code_postal, type_etablissement, nom_etablissement, adresse, email)
VALUES
    -- Pharmacies (type 1)
    (10000000000001, 75001, 1, 'Pharmacie Centrale Paris 1er', '15 Rue de Rivoli', 'contact@pharma-paris1.fr'),
    (10000000000002, 69001, 1, 'Pharmacie du Rhône', '8 Place Bellecour, Lyon', 'contact@pharma-rhone.fr'),
    (10000000000003, 13001, 1, 'Pharmacie Marseille Vieux-Port', '22 Quai des Belges, Marseille', 'contact@pharma-marseille.fr'),
    (10000000000004, 33000, 1, 'Pharmacie Bordeaux Centre', '45 Cours de l''Intendance, Bordeaux', 'contact@pharma-bordeaux.fr'),
    (10000000000005, 31000, 1, 'Pharmacie Toulouse Capitole', '12 Place du Capitole, Toulouse', 'contact@pharma-toulouse.fr'),

    -- Hôpitaux (type 2)
    (20000000000001, 75012, 2, 'Hôpital Saint-Antoine', '184 Rue du Faubourg Saint-Antoine, Paris', 'contact@hopital-saint-antoine.fr'),
    (20000000000002, 69003, 2, 'Hôpital Edouard Herriot', '5 Place d''Arsonval, Lyon', 'contact@hopital-herriot.fr'),
    (20000000000003, 13005, 2, 'Hôpital de la Timone', '264 Rue Saint-Pierre, Marseille', 'contact@hopital-timone.fr'),
    (20000000000004, 33000, 2, 'CHU de Bordeaux', 'Place Amélie Raba-Léon, Bordeaux', 'contact@chu-bordeaux.fr'),
    (20000000000005, 31059, 2, 'CHU de Toulouse', '330 Avenue de Grande-Bretagne, Toulouse', 'contact@chu-toulouse.fr'),

    -- Cliniques (type 3)
    (30000000000001, 75013, 3, 'Clinique Sainte-Anne', '78 Rue de la Santé, Paris', 'contact@clinique-sainte-anne.fr'),
    (30000000000002, 69002, 3, 'Clinique de la Sauvegarde', '29 Avenue des Sources, Lyon', 'contact@clinique-sauvegarde.fr'),
    (30000000000003, 13008, 3, 'Clinique Clairval', '317 Boulevard du Redon, Marseille', 'contact@clinique-clairval.fr'),
    (30000000000004, 33200, 3, 'Clinique Saint-Augustin', '114 Avenue d''Ares, Bordeaux', 'contact@clinique-saint-augustin.fr'),
    (30000000000005, 31400, 3, 'Clinique des Cèdres', '21 Rue de la République, Toulouse', 'contact@clinique-cedres.fr'),

    -- Pharmacies supplémentaires
    (10000000000006, 59000, 1, 'Pharmacie Lille Grand Place', '10 Place du Général de Gaulle, Lille', 'contact@pharma-lille.fr'),
    (10000000000007, 67000, 1, 'Pharmacie Strasbourg Cathédrale', '18 Rue Mercière, Strasbourg', 'contact@pharma-strasbourg.fr'),
    (10000000000008, 44000, 1, 'Pharmacie Nantes Commerce', '5 Place du Commerce, Nantes', 'contact@pharma-nantes.fr'),
    (10000000000009, 34000, 1, 'Pharmacie Montpellier Comédie', '8 Place de la Comédie, Montpellier', 'contact@pharma-montpellier.fr'),
    (10000000000010, 06000, 1, 'Pharmacie Nice Masséna', '25 Avenue Jean Médecin, Nice', 'contact@pharma-nice.fr');

-- ================================
-- 8) INDISPONIBILITE (20 entries)
-- ================================
INSERT INTO public.indisponibilite_entity (id_indisponibilite, date_debut, date_fin, statut, cis) VALUES
                                                                                                      -- Ruptures temporaires
                                                                                                      (DEFAULT, DATE '2025-12-01', DATE '2025-12-15', 1, 2001),
                                                                                                      (DEFAULT, DATE '2025-12-05', DATE '2025-12-20', 1, 2004),
                                                                                                      (DEFAULT, DATE '2025-12-10', DATE '2025-12-25', 1, 2012),

                                                                                                      -- Ruptures prolongées
                                                                                                      (DEFAULT, DATE '2025-11-01', DATE '2026-02-01', 2, 2015),
                                                                                                      (DEFAULT, DATE '2025-10-15', DATE '2026-01-15', 2, 2020),
                                                                                                      (DEFAULT, DATE '2025-12-01', DATE '2026-03-01', 2, 2023),

                                                                                                      -- Arrêts de commercialisation
                                                                                                      (DEFAULT, DATE '2025-06-01', NULL, 0, 2003),
                                                                                                      (DEFAULT, DATE '2025-08-15', NULL, 0, 2008),

                                                                                                      -- Indisponibilités planifiées
                                                                                                      (DEFAULT, DATE '2026-01-10', DATE '2026-01-20', 1, 2005),
                                                                                                      (DEFAULT, DATE '2026-02-01', DATE '2026-02-15', 1, 2009),
                                                                                                      (DEFAULT, DATE '2026-03-01', DATE '2026-03-10', 1, 2013),
                                                                                                      (DEFAULT, DATE '2026-01-05', DATE '2026-01-25', 1, 2017),
                                                                                                      (DEFAULT, DATE '2026-02-10', DATE '2026-02-28', 1, 2019),

                                                                                                      -- Problèmes de fabrication
                                                                                                      (DEFAULT, DATE '2025-11-20', DATE '2026-01-20', 2, 2006),
                                                                                                      (DEFAULT, DATE '2025-12-15', DATE '2026-02-15', 2, 2010),
                                                                                                      (DEFAULT, DATE '2025-11-01', DATE '2026-04-01', 2, 2014),

                                                                                                      -- Retraits temporaires
                                                                                                      (DEFAULT, DATE '2025-12-01', DATE '2025-12-31', 1, 2018),
                                                                                                      (DEFAULT, DATE '2025-11-15', DATE '2025-12-30', 1, 2021),
                                                                                                      (DEFAULT, DATE '2026-01-01', DATE '2026-01-31', 1, 2022),
                                                                                                      (DEFAULT, DATE '2026-02-01', DATE '2026-02-20', 1, 2024)