# TP Calcul Impôt Salariés - ESMT

## 📋 Description du Projet

Projet de test et assurance qualité logiciel pour le calcul de l'impôt sur le revenu des salariés, développé dans le cadre du cours **Assurance Qualité Logiciels** du Master Professionnel en Systèmes d'Information (MP-SI) de l'ESMT.

## 🎯 Objectifs

- Implémenter un système de calcul d'impôt selon les spécifications fournies
- Mettre en place des tests unitaires avec JUnit 5
- Utiliser des tests paramétrés avec `@CsvSource`
- Appliquer les bonnes pratiques d'assurance qualité logicielle

## 📐 Règles de Calcul

### Nombre de Parts Fiscales
- **Célibataire** : 1,5 part de base
- **Marié(e)** : 2 parts de base
- **Par enfant** : +0,5 part
- **Plafond** : Maximum 5 parts

**Exemples :**
- Célibataire sans enfant : 1,5 parts
- Célibataire 3 enfants : 3 parts (1,5 + 3 × 0,5)
- Marié 3 enfants : 3,5 parts (2 + 3 × 0,5)
- Marié 8 enfants : 5 parts (2 + 4 × 0,5, plafonné à 5)

### Abattement Fiscal
- **Taux** : 30% du salaire brut
- **Plafond** : 300 000 F

### Salaire
- **Minimum** : 60 000 F
- **Maximum** : 3 000 000 F

### Revenu Imposable
```
Revenu Imposable = (Salaire Brut - Abattement) / Nombre de Parts
```

## 🏗️ Structure du Projet

```
TP_Impot_Salaires/
├── pom.xml                                    # Configuration Maven
├── README.md                                  # Documentation
├── PROTOCOLE_TEST.md                          # Protocole de test
├── src/
│   ├── main/java/sn/esmt/impot/
│   │   ├── SituationFamiliale.java           # Enum pour la situation familiale
│   │   ├── Employe.java                      # Classe métier Employé
│   │   └── CalculateurImpot.java             # Logique de calcul
│   └── test/java/sn/esmt/impot/
│       └── CalculateurImpotTest.java         # Tests JUnit 5
```

## 🛠️ Prérequis

- **Java** : JDK 11 ou supérieur
- **Maven** : Version 3.6 ou supérieure
- **IDE** : IntelliJ IDEA, Eclipse, ou VS Code

## 🚀 Installation et Exécution

### 1. Cloner ou télécharger le projet

```bash
cd TP_Impot_Salaires
```

### 2. Compiler le projet

```bash
mvn clean compile
```

### 3. Exécuter les tests

```bash
mvn test
```

### 4. Générer un rapport de tests

```bash
mvn surefire-report:report
```

Le rapport sera disponible dans : `target/surefire-reports/`

## 📊 Tests Implémentés

### Tests Paramétrés (@CsvSource)

1. **Test du nombre de parts** : 11 cas de test
   - Célibataires avec 0 à 7 enfants
   - Mariés avec 0 à 8 enfants
   - Vérification du plafond de 5 parts

2. **Test de l'abattement** : 6 cas de test
   - Salaires de 60 000 à 3 000 000
   - Vérification du plafond de 300 000

3. **Test du revenu imposable** : 7 cas de test
   - Différentes combinaisons de salaires, situations et enfants
   - Vérification des calculs complexes

4. **Test du salaire net** : 5 cas de test
   - Vérification de la déduction de l'abattement

### Tests de Validation

5. **Tests de contraintes** : 4 tests
   - Salaire minimum/maximum
   - Nombre d'enfants négatif
   - Situation familiale nulle

6. **Tests aux limites** : 3 tests
   - Valeurs minimales et maximales acceptables
   - Plafond du nombre de parts

### Test Fonctionnel

7. **Test du résumé fiscal** : 1 test
   - Vérification de la génération du rapport

## 📈 Résultats Attendus

Tous les tests (39 au total) devraient passer avec succès :

```
[INFO] Tests run: 39, Failures: 0, Errors: 0, Skipped: 0
```

## 💡 Exemples d'Utilisation

### Exemple 1 : Célibataire sans enfant

```java
Employe employe = new Employe(100000, SituationFamiliale.CELIBATAIRE, 0);

double parts = CalculateurImpot.calculerNombreParts(employe);
// Résultat: 1.5 parts

double abattement = CalculateurImpot.calculerAbattement(employe.getSalaireBrut());
// Résultat: 30000 F

double revenuImposable = CalculateurImpot.calculerRevenuImposable(employe);
// Résultat: 46666.67 F/part
```

### Exemple 2 : Marié avec 3 enfants

```java
Employe employe = new Employe(500000, SituationFamiliale.MARIE, 3);

double parts = CalculateurImpot.calculerNombreParts(employe);
// Résultat: 3.5 parts (2 + 3×0.5)

double salaireNet = CalculateurImpot.calculerSalaireNet(employe);
// Résultat: 350000 F (500000 - 150000)

System.out.println(CalculateurImpot.genererResumeFiscal(employe));
```

## 📝 Protocole de Test

Consultez le fichier `PROTOCOLE_TEST.md` pour le détail complet de tous les tests effectués avec :
- Identifiant du test
- Description
- Données d'entrée
- Résultat attendu
- Résultat obtenu
- Statut (PASS/FAIL)

## 👨‍🏫 Informations Académiques

- **Établissement** : École Supérieure Multinationale des Télécommunications (ESMT)
- **Cours** : Assurance Qualité Logiciels
- **Formation** : Master Professionnel en Systèmes d'Information (MP-SI)
- **Niveau** : M2 - Ingénierie des Systèmes d'Information
- **Date** : 26 janvier 2026

## 📚 Ressources

- [Documentation JUnit 5](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Getting Started](https://maven.apache.org/guides/getting-started/)
- [ISTQB Certification](https://www.istqb.org/)

## 📄 Licence

Projet académique - ESMT 2026

## 👤 Auteur

Étudiant(e) du Master MP-SI - ESMT
