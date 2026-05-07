#!/bin/bash

# Script de build complet (compilation + déploiement)

TOMCAT_HOME="${1:-/home/ranto/tomcat}"

echo "Script de build complet"
echo ""

# Lancer la compilation
./compile.sh
if [ $? -ne 0 ]; then
    exit 1
fi

echo ""
echo "================================"

# Lancer le déploiement
./deploy.sh $TOMCAT_HOME

