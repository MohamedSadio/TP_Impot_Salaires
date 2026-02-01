# PROTOCOLE DE TEST - CALCUL IMPÔT SALARIÉS

## Informations Générales

- **Projet** : TP Calcul Impôt Salariés
- **Cours** : Assurance Qualité Logiciels
- **Établissement** : ESMT
- **Date de test** : 26 janvier 2026
- **Testeur** : [À compléter]
- **Version logiciel** : 1.0.0

---

## TABLE DES MATIÈRES

1. [Tests du Nombre de Parts](#1-tests-du-nombre-de-parts)
2. [Tests de l'Abattement Fiscal](#2-tests-de-labattement-fiscal)
3. [Tests du Revenu Imposable](#3-tests-du-revenu-imposable)
4. [Tests du Salaire Net](#4-tests-du-salaire-net)
5. [Tests de Validation des Contraintes](#5-tests-de-validation-des-contraintes)
6. [Tests aux Valeurs Limites](#6-tests-aux-valeurs-limites)
7. [Test Fonctionnel](#7-test-fonctionnel)
8. [Résumé des Résultats](#8-résumé-des-résultats)

---

## 1. TESTS DU NOMBRE DE PARTS

### TEST_001 - Célibataire sans enfant
- **Objectif** : Vérifier le calcul pour un célibataire sans enfant
- **Données d'entrée** :
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 0
  - Salaire brut : 100 000 F
- **Résultat attendu** : 1,5 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_002 - Célibataire avec 1 enfant
- **Objectif** : Vérifier le calcul pour un célibataire avec 1 enfant
- **Données d'entrée** :
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 1
  - Salaire brut : 100 000 F
- **Résultat attendu** : 2,0 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_003 - Célibataire avec 2 enfants
- **Objectif** : Vérifier le calcul pour un célibataire avec 2 enfants
- **Données d'entrée** :
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 2
  - Salaire brut : 100 000 F
- **Résultat attendu** : 2,5 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_004 - Célibataire avec 3 enfants
- **Objectif** : Vérifier le calcul pour un célibataire avec 3 enfants
- **Données d'entrée** :
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 3
  - Salaire brut : 100 000 F
- **Résultat attendu** : 3,0 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_005 - Marié sans enfant
- **Objectif** : Vérifier le calcul pour un marié sans enfant
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 0
  - Salaire brut : 100 000 F
- **Résultat attendu** : 2,0 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_006 - Marié avec 1 enfant
- **Objectif** : Vérifier le calcul pour un marié avec 1 enfant
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 1
  - Salaire brut : 100 000 F
- **Résultat attendu** : 2,5 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_007 - Marié avec 2 enfants
- **Objectif** : Vérifier le calcul pour un marié avec 2 enfants
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 2
  - Salaire brut : 100 000 F
- **Résultat attendu** : 3,0 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_008 - Marié avec 3 enfants
- **Objectif** : Vérifier le calcul pour un marié avec 3 enfants (cas du sujet)
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 3
  - Salaire brut : 100 000 F
- **Résultat attendu** : 3,5 parts
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_009 - Marié avec 6 enfants (plafond)
- **Objectif** : Vérifier l'application du plafond de 5 parts
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 6
  - Salaire brut : 100 000 F
- **Calcul théorique** : 2 + 6×0,5 = 5,0
- **Résultat attendu** : 5,0 parts (plafond)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_010 - Marié avec 8 enfants (plafond dépassé)
- **Objectif** : Vérifier le plafonnement à 5 parts (cas du sujet)
- **Données d'entrée** :
  - Situation : MARIE
  - Nombre d'enfants : 8
  - Salaire brut : 100 000 F
- **Calcul théorique** : 2 + 8×0,5 = 6,0 > 5
- **Résultat attendu** : 5,0 parts (plafond appliqué)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_011 - Célibataire avec 7 enfants (plafond)
- **Objectif** : Vérifier le plafond pour un célibataire avec nombreux enfants
- **Données d'entrée** :
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 7
  - Salaire brut : 100 000 F
- **Calcul théorique** : 1,5 + 7×0,5 = 5,0
- **Résultat attendu** : 5,0 parts (plafond)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 2. TESTS DE L'ABATTEMENT FISCAL

### TEST_012 - Abattement sur salaire minimum
- **Objectif** : Vérifier le calcul de l'abattement pour le salaire minimum
- **Données d'entrée** :
  - Salaire brut : 60 000 F
- **Calcul** : 60 000 × 30% = 18 000 F
- **Résultat attendu** : 18 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_013 - Abattement standard (100 000)
- **Objectif** : Vérifier le calcul de l'abattement standard
- **Données d'entrée** :
  - Salaire brut : 100 000 F
- **Calcul** : 100 000 × 30% = 30 000 F
- **Résultat attendu** : 30 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_014 - Abattement standard (500 000)
- **Objectif** : Vérifier le calcul de l'abattement avant plafond
- **Données d'entrée** :
  - Salaire brut : 500 000 F
- **Calcul** : 500 000 × 30% = 150 000 F
- **Résultat attendu** : 150 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_015 - Abattement à la limite du plafond
- **Objectif** : Vérifier l'abattement quand le plafond est atteint
- **Données d'entrée** :
  - Salaire brut : 1 000 000 F
- **Calcul** : 1 000 000 × 30% = 300 000 F (= plafond)
- **Résultat attendu** : 300 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_016 - Abattement plafonné (2 000 000)
- **Objectif** : Vérifier le plafonnement de l'abattement
- **Données d'entrée** :
  - Salaire brut : 2 000 000 F
- **Calcul** : 2 000 000 × 30% = 600 000 F > 300 000 F
- **Résultat attendu** : 300 000 F (plafonné)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_017 - Abattement plafonné sur salaire maximum
- **Objectif** : Vérifier le plafonnement pour le salaire maximum
- **Données d'entrée** :
  - Salaire brut : 3 000 000 F
- **Calcul** : 3 000 000 × 30% = 900 000 F > 300 000 F
- **Résultat attendu** : 300 000 F (plafonné)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 3. TESTS DU REVENU IMPOSABLE

### TEST_018 - Revenu imposable célibataire sans enfant
- **Objectif** : Vérifier le calcul du revenu imposable
- **Données d'entrée** :
  - Salaire brut : 100 000 F
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 0
- **Calcul** : (100 000 - 30 000) / 1,5 = 46 666,67 F/part
- **Résultat attendu** : 46 666,67 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_019 - Revenu imposable célibataire 3 enfants
- **Objectif** : Vérifier le calcul avec plusieurs enfants
- **Données d'entrée** :
  - Salaire brut : 100 000 F
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 3
- **Calcul** : (100 000 - 30 000) / 3,0 = 23 333,33 F/part
- **Résultat attendu** : 23 333,33 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_020 - Revenu imposable marié sans enfant
- **Objectif** : Vérifier le calcul pour un couple sans enfant
- **Données d'entrée** :
  - Salaire brut : 200 000 F
  - Situation : MARIE
  - Nombre d'enfants : 0
- **Calcul** : (200 000 - 60 000) / 2,0 = 70 000,00 F/part
- **Résultat attendu** : 70 000,00 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_021 - Revenu imposable marié 3 enfants (cas du sujet)
- **Objectif** : Vérifier le cas standard du sujet
- **Données d'entrée** :
  - Salaire brut : 200 000 F
  - Situation : MARIE
  - Nombre d'enfants : 3
- **Calcul** : (200 000 - 60 000) / 3,5 = 40 000,00 F/part
- **Résultat attendu** : 40 000,00 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_022 - Revenu imposable avec plafonds combinés
- **Objectif** : Vérifier le calcul avec plafond parts ET abattement
- **Données d'entrée** :
  - Salaire brut : 1 000 000 F
  - Situation : MARIE
  - Nombre d'enfants : 8
- **Calcul** : (1 000 000 - 300 000) / 5,0 = 140 000,00 F/part
- **Résultat attendu** : 140 000,00 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_023 - Revenu imposable salaire minimum
- **Objectif** : Vérifier le calcul sur salaire minimum
- **Données d'entrée** :
  - Salaire brut : 60 000 F
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 0
- **Calcul** : (60 000 - 18 000) / 1,5 = 28 000,00 F/part
- **Résultat attendu** : 28 000,00 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_024 - Revenu imposable salaire maximum
- **Objectif** : Vérifier le calcul sur salaire maximum
- **Données d'entrée** :
  - Salaire brut : 3 000 000 F
  - Situation : MARIE
  - Nombre d'enfants : 5
- **Calcul** : (3 000 000 - 300 000) / 5,0 = 540 000,00 F/part
- **Résultat attendu** : 540 000,00 F/part
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 4. TESTS DU SALAIRE NET

### TEST_025 - Salaire net pour 60 000
- **Objectif** : Vérifier le calcul du salaire net sur salaire minimum
- **Données d'entrée** :
  - Salaire brut : 60 000 F
- **Calcul** : 60 000 - 18 000 = 42 000 F
- **Résultat attendu** : 42 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_026 - Salaire net pour 100 000
- **Objectif** : Vérifier le calcul du salaire net standard
- **Données d'entrée** :
  - Salaire brut : 100 000 F
- **Calcul** : 100 000 - 30 000 = 70 000 F
- **Résultat attendu** : 70 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_027 - Salaire net pour 500 000
- **Objectif** : Vérifier le calcul avant plafond abattement
- **Données d'entrée** :
  - Salaire brut : 500 000 F
- **Calcul** : 500 000 - 150 000 = 350 000 F
- **Résultat attendu** : 350 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_028 - Salaire net pour 1 000 000
- **Objectif** : Vérifier le calcul avec abattement plafonné
- **Données d'entrée** :
  - Salaire brut : 1 000 000 F
- **Calcul** : 1 000 000 - 300 000 = 700 000 F
- **Résultat attendu** : 700 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_029 - Salaire net pour 3 000 000
- **Objectif** : Vérifier le calcul sur salaire maximum
- **Données d'entrée** :
  - Salaire brut : 3 000 000 F
- **Calcul** : 3 000 000 - 300 000 = 2 700 000 F
- **Résultat attendu** : 2 700 000 F
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 5. TESTS DE VALIDATION DES CONTRAINTES

### TEST_030 - Rejet salaire inférieur au minimum
- **Objectif** : Vérifier le rejet d'un salaire < 60 000
- **Données d'entrée** :
  - Salaire brut : 50 000 F
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 0
- **Résultat attendu** : Exception IllegalArgumentException
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_031 - Rejet salaire supérieur au maximum
- **Objectif** : Vérifier le rejet d'un salaire > 3 000 000
- **Données d'entrée** :
  - Salaire brut : 3 500 000 F
  - Situation : MARIE
  - Nombre d'enfants : 2
- **Résultat attendu** : Exception IllegalArgumentException
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_032 - Rejet nombre d'enfants négatif
- **Objectif** : Vérifier le rejet d'un nombre d'enfants négatif
- **Données d'entrée** :
  - Salaire brut : 100 000 F
  - Situation : MARIE
  - Nombre d'enfants : -1
- **Résultat attendu** : Exception IllegalArgumentException
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_033 - Rejet situation familiale nulle
- **Objectif** : Vérifier le rejet d'une situation null
- **Données d'entrée** :
  - Salaire brut : 100 000 F
  - Situation : null
  - Nombre d'enfants : 2
- **Résultat attendu** : Exception IllegalArgumentException
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 6. TESTS AUX VALEURS LIMITES

### TEST_034 - Acceptation salaire minimum exacte
- **Objectif** : Vérifier l'acceptation du salaire minimum (60 000)
- **Données d'entrée** :
  - Salaire brut : 60 000 F
  - Situation : CELIBATAIRE
  - Nombre d'enfants : 0
- **Résultat attendu** : Création réussie, salaire = 60 000
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_035 - Acceptation salaire maximum exacte
- **Objectif** : Vérifier l'acceptation du salaire maximum (3 000 000)
- **Données d'entrée** :
  - Salaire brut : 3 000 000 F
  - Situation : MARIE
  - Nombre d'enfants : 2
- **Résultat attendu** : Création réussie, salaire = 3 000 000
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

### TEST_036 - Plafond nombre de parts non dépassable
- **Objectif** : Vérifier que le plafond de 5 parts est strictement respecté
- **Données d'entrée** :
  - Salaire brut : 100 000 F
  - Situation : MARIE
  - Nombre d'enfants : 10
- **Calcul théorique** : 2 + 10×0,5 = 7 parts
- **Résultat attendu** : 5,0 parts (plafond strict)
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 7. TEST FONCTIONNEL

### TEST_037 - Génération du résumé fiscal
- **Objectif** : Vérifier la génération complète d'un résumé fiscal
- **Données d'entrée** :
  - Salaire brut : 200 000 F
  - Situation : MARIE
  - Nombre d'enfants : 2
- **Résultat attendu** : 
  - Résumé contenant toutes les informations
  - Format correct avec titre
  - Calculs corrects affichés
- **Résultat obtenu** : _______________
- **Statut** : ☐ PASS ☐ FAIL

---

## 8. RÉSUMÉ DES RÉSULTATS

### Statistiques Globales

| Catégorie | Nombre de tests | PASS | FAIL | Taux de réussite |
|-----------|----------------|------|------|------------------|
| Nombre de parts | 11 | ___ | ___ | ___% |
| Abattement fiscal | 6 | ___ | ___ | ___% |
| Revenu imposable | 7 | ___ | ___ | ___% |
| Salaire net | 5 | ___ | ___ | ___% |
| Validation contraintes | 4 | ___ | ___ | ___% |
| Valeurs limites | 3 | ___ | ___ | ___% |
| Test fonctionnel | 1 | ___ | ___ | ___% |
| **TOTAL** | **37** | **___** | **___** | **___%** |

### Anomalies Détectées

| ID Anomalie | Test concerné | Description | Sévérité | Statut |
|-------------|---------------|-------------|----------|--------|
| ___ | ___ | ___ | ___ | ___ |

### Observations Générales

[À compléter après l'exécution des tests]

### Recommandations

[À compléter après analyse des résultats]

---

## Signatures

**Testeur** : _________________________ Date : __________

**Validateur** : ______________________ Date : __________

**Responsable QA** : __________________ Date : __________
