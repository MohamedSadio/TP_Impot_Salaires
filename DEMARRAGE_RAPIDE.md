# 🚀 GUIDE DE DÉMARRAGE RAPIDE

## Installation et Configuration

### Prérequis
- Java JDK 11 ou supérieur
- Maven 3.6 ou supérieur
- Un IDE Java (IntelliJ IDEA, Eclipse, VS Code)

### Vérifier les installations

```bash
# Vérifier Java
java -version

# Vérifier Maven
mvn -version
```

## Structure du Projet Créé

```
TP_Impot_Salaires/
│
├── 📄 pom.xml                          # Configuration Maven
├── 📄 README.md                        # Documentation complète
├── 📄 PROTOCOLE_TEST.md                # Protocole de test détaillé
├── 📄 DEMARRAGE_RAPIDE.md              # Ce fichier
├── 📄 .gitignore                       # Fichiers à ignorer par Git
├── 📄 run-tests.sh                     # Script d'exécution rapide
│
└── src/
    ├── main/java/sn/esmt/impot/
    │   ├── 📝 SituationFamiliale.java      # Enum (CELIBATAIRE/MARIE)
    │   ├── 📝 Employe.java                 # Classe métier
    │   ├── 📝 CalculateurImpot.java        # Logique de calcul
    │   └── 📝 Main.java                    # Démonstration (optionnel)
    │
    └── test/java/sn/esmt/impot/
        └── 📝 CalculateurImpotTest.java    # 37 tests JUnit
```

## Commandes Essentielles

### 1️⃣ Compiler le projet
```bash
mvn clean compile
```

### 2️⃣ Exécuter les tests
```bash
mvn test
```

### 3️⃣ Exécuter les tests avec le script
```bash
./run-tests.sh
```

### 4️⃣ Générer un rapport de tests
```bash
mvn surefire-report:report
```
Rapport généré dans : `target/surefire-reports/`

### 5️⃣ Exécuter la démonstration (optionnel)
```bash
mvn exec:java -Dexec.mainClass="sn.esmt.impot.Main"
```

### 6️⃣ Tout nettoyer
```bash
mvn clean
```

## Ouvrir le Projet dans un IDE

### IntelliJ IDEA
1. File → Open
2. Sélectionner le dossier `TP_Impot_Salaires`
3. Attendre l'import Maven automatique
4. Clic droit sur `CalculateurImpotTest.java` → Run Tests

### Eclipse
1. File → Import → Existing Maven Projects
2. Sélectionner le dossier `TP_Impot_Salaires`
3. Finish
4. Clic droit sur `CalculateurImpotTest.java` → Run As → JUnit Test

### VS Code
1. File → Open Folder
2. Sélectionner le dossier `TP_Impot_Salaires`
3. Installer l'extension "Extension Pack for Java"
4. Ouvrir `CalculateurImpotTest.java` et cliquer sur "Run Test"

## Résultats Attendus

Quand vous exécutez `mvn test`, vous devriez voir :

```
[INFO] Tests run: 37, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

### Détail des 37 tests :
- ✅ 11 tests pour le nombre de parts
- ✅ 6 tests pour l'abattement fiscal
- ✅ 7 tests pour le revenu imposable
- ✅ 5 tests pour le salaire net
- ✅ 4 tests de validation des contraintes
- ✅ 3 tests aux valeurs limites
- ✅ 1 test fonctionnel (résumé fiscal)

## Comprendre les Tests Paramétrés

### Exemple de test avec @CsvSource

```java
@ParameterizedTest
@CsvSource({
    "CELIBATAIRE, 0, 1.5",   // Ligne 1
    "MARIE, 3, 3.5"          // Ligne 2
})
void test(SituationFamiliale sit, int enfants, double parts) {
    // Ce test s'exécute 2 fois (une par ligne CSV)
}
```

## Remplir le Protocole de Test

1. Ouvrir `PROTOCOLE_TEST.md`
2. Exécuter `mvn test`
3. Pour chaque test :
   - Noter le résultat obtenu
   - Cocher ☑ PASS ou ☑ FAIL
4. Compléter les statistiques à la fin

## Aide au Débogage

### Si la compilation échoue
```bash
# Vérifier la version Java
java -version

# Nettoyer et recompiler
mvn clean compile
```

### Si les tests échouent
```bash
# Exécuter un seul test
mvn test -Dtest=CalculateurImpotTest#testCalculerNombreParts

# Voir les détails d'erreur
cat target/surefire-reports/*.txt
```

### Si Maven ne trouve pas les dépendances
```bash
# Forcer le téléchargement
mvn dependency:purge-local-repository
mvn clean install
```

## Points Clés du Projet

### Règles Métier Implémentées

1. **Nombre de parts** :
   - Célibataire : 1,5 + 0,5 par enfant
   - Marié : 2 + 0,5 par enfant
   - Maximum : 5 parts

2. **Abattement** :
   - 30% du salaire brut
   - Plafonné à 300 000 F

3. **Salaire** :
   - Minimum : 60 000 F
   - Maximum : 3 000 000 F

4. **Revenu imposable** :
   - (Salaire brut - Abattement) / Nombre de parts

### Validations Implémentées

- ✅ Salaire entre 60 000 et 3 000 000
- ✅ Nombre d'enfants ≥ 0
- ✅ Situation familiale non nulle
- ✅ Plafond de parts respecté
- ✅ Plafond d'abattement respecté

## Ressources et Documentation

- 📖 README.md - Documentation complète du projet
- 📋 PROTOCOLE_TEST.md - Template de protocole de test
- 🔗 [Documentation JUnit 5](https://junit.org/junit5/docs/current/user-guide/)
- 🔗 [Documentation Maven](https://maven.apache.org/guides/)

## Support

Pour toute question concernant :
- Les spécifications → Voir le PDF du TP
- La configuration Maven → Voir pom.xml
- Les tests → Voir CalculateurImpotTest.java
- L'utilisation → Voir README.md

## Checklist Avant Rendu

- [ ] Les 37 tests passent avec succès
- [ ] Le protocole de test est rempli
- [ ] Le code est bien commenté
- [ ] Le projet compile sans erreur
- [ ] Le rapport Surefire est généré
- [ ] Les fichiers sont bien organisés

---

**Bonne chance pour votre TP ! 🎓**
