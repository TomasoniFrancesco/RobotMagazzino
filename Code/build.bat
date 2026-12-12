@echo off
rem Genera parser e lexer con ANTLR 3.4, compila e crea ..\Exe\RobotMagazzino.jar
cd /d "%~dp0"
set ANTLR=lib\antlr-3.4-complete.jar
if exist bin rmdir /s /q bin
mkdir bin
java -cp %ANTLR% org.antlr.Tool -o src\compilerPackage -fo src\compilerPackage src\compilerPackage\MapGrammar.g src\compilerPackage\MissionGrammar.g || exit /b 1
dir /s /b src\*.java > sources.txt
javac --release 17 -encoding UTF-8 -cp %ANTLR% -d bin @sources.txt || exit /b 1
del sources.txt
if not exist ..\Exe mkdir ..\Exe
(echo Main-Class: testerPackage.Main& echo Class-Path: ../Code/lib/antlr-3.4-complete.jar) > bin\MANIFEST.MF
jar cfm ..\Exe\RobotMagazzino.jar bin\MANIFEST.MF -C bin .
echo OK: ..\Exe\RobotMagazzino.jar
