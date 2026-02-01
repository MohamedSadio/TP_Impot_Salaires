#!/bin/bash

echo "======================================="
echo "  TP CALCUL IMPÔT SALARIÉS - ESMT"
echo "======================================="
echo ""

# Vérifier si Maven est installé
if ! command -v mvn &> /dev/null
then
    echo "❌ Maven n'est pas installé. Veuillez installer Maven pour continuer."
    exit 1
fi

echo "✅ Maven détecté : $(mvn -version | head -n 1)"
echo ""

# Nettoyer le projet
echo "🧹 Nettoyage du projet..."
mvn clean > /dev/null 2>&1

# Compiler le projet
echo "🔨 Compilation du projet..."
if mvn compile > /dev/null 2>&1; then
    echo "✅ Compilation réussie"
else
    echo "❌ Erreur de compilation"
    exit 1
fi

echo ""

# Exécuter les tests
echo "🧪 Exécution des tests..."
echo "======================================="
mvn test

echo ""
echo "======================================="
echo "📊 Résumé des tests disponible dans:"
echo "    target/surefire-reports/"
echo "======================================="
