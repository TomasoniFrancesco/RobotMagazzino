#!/bin/sh
# Genera parser e lexer con ANTLR 3.4, compila e crea Exe/RobotMagazzino.jar
set -e
cd "$(dirname "$0")"
ANTLR=lib/antlr-3.4-complete.jar
rm -rf bin && mkdir -p bin
java -cp $ANTLR org.antlr.Tool -o src/compilerPackage -fo src/compilerPackage src/compilerPackage/MapGrammar.g src/compilerPackage/MissionGrammar.g
javac --release 17 -encoding UTF-8 -cp $ANTLR -d bin $(find src -name '*.java')
mkdir -p ../Exe
printf 'Main-Class: testerPackage.Main\nClass-Path: ../Code/lib/antlr-3.4-complete.jar\n' > bin/MANIFEST.MF
jar cfm ../Exe/RobotMagazzino.jar bin/MANIFEST.MF -C bin .
echo "OK: ../Exe/RobotMagazzino.jar"
