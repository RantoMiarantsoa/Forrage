#!/bin/bash

# Script de compilation uniquement

echo "================================"
echo "Compilation du projet Maven"
echo "================================"

mvn clean package

if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilation réussie!"
    echo "Le fichier WAR est dans: target/hibernate-maven-1.0-SNAPSHOT.war"
else
    echo ""
    echo "✗ Erreur de compilation"
    exit 1
fi
