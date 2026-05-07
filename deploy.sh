#!/bin/bash

# Script de déploiement vers Tomcat

# Définition des variables
APP_NAME="forrage"
WAR_FILE="target/hibernate-maven-1.0-SNAPSHOT.war"
TOMCAT_HOME="${1:-/home/ranto/tomcat}"
TOMCAT_WEBAPPS="$TOMCAT_HOME/webapps"

echo "================================"
echo "Déploiement vers Tomcat"
echo "================================"

# Vérifier si le WAR existe
if [ ! -f "$WAR_FILE" ]; then
    echo "✗ Erreur: Fichier WAR non trouvé à $WAR_FILE"
    echo "Veuillez d'abord compiler avec ./compile.sh"
    exit 1
fi

# Vérifier si Tomcat existe
if [ ! -d "$TOMCAT_WEBAPPS" ]; then
    echo "✗ Erreur: Tomcat non trouvé à $TOMCAT_HOME"
    echo "Usage: ./deploy.sh /chemin/vers/tomcat"
    exit 1
fi

echo "TOMCAT_HOME: $TOMCAT_HOME"
echo "APP_NAME: $APP_NAME"
echo ""

# Arrêter Tomcat
echo "Arrêt de Tomcat..."
$TOMCAT_HOME/bin/shutdown.sh 2>/dev/null
sleep 3

# Supprimer l'ancienne version
echo "Suppression de l'ancienne version..."
rm -f $TOMCAT_WEBAPPS/hibernate-maven-1.0-SNAPSHOT.war
rm -f $TOMCAT_WEBAPPS/Forrage.war
rm -f $TOMCAT_WEBAPPS/$APP_NAME.war
rm -rf $TOMCAT_WEBAPPS/hibernate-maven-1.0-SNAPSHOT
rm -rf $TOMCAT_WEBAPPS/Forrage
rm -rf $TOMCAT_WEBAPPS/$APP_NAME

# Copier le nouveau WAR
echo "Copie du WAR..."
cp -f $WAR_FILE $TOMCAT_WEBAPPS/$APP_NAME.war

if [ $? -eq 0 ]; then
    echo "✓ WAR copié avec succès!"
else
    echo "✗ Erreur lors de la copie du WAR"
    exit 1
fi

echo ""

# Démarrer Tomcat
echo "Démarrage de Tomcat..."
$TOMCAT_HOME/bin/startup.sh

echo ""
echo "✓ Déploiement terminé!"
echo "Application disponible à: http://localhost:8080/$APP_NAME/demandes/create"
